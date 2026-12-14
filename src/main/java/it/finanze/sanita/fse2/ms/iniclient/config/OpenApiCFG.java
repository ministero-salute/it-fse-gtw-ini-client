/*
 * SPDX-License-Identifier: AGPL-3.0-or-later
 * 
 * Copyright (C) 2023 Ministero della Salute
 * 
 * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
 * 
 * You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
package it.finanze.sanita.fse2.ms.iniclient.config;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestParam;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.media.ArraySchema;
import io.swagger.v3.oas.models.media.BooleanSchema;
import io.swagger.v3.oas.models.media.Encoding;
import io.swagger.v3.oas.models.media.IntegerSchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.servers.Server;
import it.finanze.sanita.fse2.ms.iniclient.controller.impl.Iti42GuidedInjector;
import it.finanze.sanita.fse2.ms.iniclient.enums.guided.GuidedChoices;

/**
 * OpenAPI configuration class
 */
@Configuration
public class OpenApiCFG {

    /** Springdoc represents form fields as request-body properties, not operation parameters. */
    @Bean
    public OpenApiCustomizer guidedFormExamples() {
        return openApi -> {
            if (openApi.getPaths() == null) return;
            var path = openApi.getPaths().get("/internal/iti-42/guided");
            if (path == null || path.getPost() == null) return;
            var body = path.getPost().getRequestBody();
            if (body == null || body.getContent() == null) return;
            var media = body.getContent().get("application/x-www-form-urlencoded");
            if (media == null || media.getSchema() == null) return;
            var form = media.getSchema();
            if (form.get$ref() != null && openApi.getComponents() != null) {
                String name = form.get$ref().substring(form.get$ref().lastIndexOf('/') + 1);
                form = openApi.getComponents().getSchemas().get(name);
            }
            if (form == null) return;

            var method = Arrays.stream(Iti42GuidedInjector.class.getDeclaredMethods())
                    .filter(candidate -> candidate.getName().equals("publish")).findFirst().orElseThrow();
            for (var field : method.getParameters()) {
                var request = field.getAnnotation(RequestParam.class);
                var documentation = field.getAnnotation(Parameter.class);
                if (request == null || documentation == null) continue;
                String name = request.name().isEmpty() ? field.getName() : request.name();
                boolean list = List.class.isAssignableFrom(field.getType());
                boolean optional = !request.required();
                var property = form.getProperties() == null ? null
                        : (Schema<?>) form.getProperties().get(name);
                if (property == null) {
                    if (list) property = new ArraySchema().items(new StringSchema());
                    else if (field.getType() == Boolean.class || field.getType() == boolean.class)
                        property = new BooleanSchema();
                    else if (field.getType() == Long.class)
                        property = new IntegerSchema().format("int64");
                    else property = new StringSchema();
                    form.addProperty(name, property);
                }
                Object example;
                try {
                    if (optional) example = list ? List.of() : "";
                    else if (list) example = new ObjectMapper().readValue(documentation.example(), List.class);
                    else if (field.getType() == Boolean.class || field.getType() == boolean.class)
                        example = Boolean.valueOf(documentation.example());
                    else if (field.getType() == Long.class) example = Long.valueOf(documentation.example());
                    else example = documentation.example();
                } catch (JsonProcessingException exception) {
                    throw new IllegalStateException("Invalid guided documentation example: " + name, exception);
                }
                property.setDescription(documentation.description() + (optional
                        ? " Esempio di formato: " + documentation.example() + ". Vuoto: omesso dal SOAP." : ""));
                property.setExample(example);
                // Swagger UI form controls use schema defaults, not always schema examples.
                // These are editable UI prefills only: @RequestParam has no business-data default.
                setDocumentationDefault(property, example);
                var allowed = GuidedChoices.allowed(name);
                if (!allowed.isEmpty()) {
                    var selection = new StringSchema();
                    selection.setEnum(allowed);
                    if (list) {
                        property.setItems(selection);
                        media.addEncoding(name, new Encoding().style(Encoding.StyleEnum.FORM).explode(true));
                    } else {
                        setDocumentationEnum(property, allowed);
                    }
                }
            }
        };
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void setDocumentationDefault(Schema schema, Object value) {
        schema.setDefault(value);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void setDocumentationEnum(Schema schema, List<String> values) {
        schema.setEnum(values);
    }

    @Bean
    public OpenApiCustomizer readableGuidedChoices() {
        return openApi -> {
            if (openApi.getPaths() == null) return;
            var path = openApi.getPaths().get("/internal/iti-42/guided");
            if (path == null || path.getPost() == null || path.getPost().getParameters() == null) return;
            for (var parameter : path.getPost().getParameters()) {
                var allowed = GuidedChoices.allowed(parameter.getName());
                if (allowed.isEmpty()) continue;
                var selection = new StringSchema();
                selection.setEnum(allowed);
                if (Set.of("eventCodes", "administrativeRequests").contains(parameter.getName())) {
                    parameter.setSchema(new ArraySchema().items(selection));
                    parameter.setExplode(true);
                } else {
                    parameter.setSchema(selection);
                }
            }
        };
    }

    @Bean
    public OpenApiCustomizer emptyGuidedOptionalParameters() {
        return openApi -> {
            if (openApi.getPaths() == null) return;
            var path = openApi.getPaths().get("/internal/iti-42/guided");
            if (path == null || path.getPost() == null || path.getPost().getParameters() == null) return;
            // Explicit model examples suppress Swagger UI's generated "string" placeholder.
            // Keep the useful nonempty examples in the descriptions, not prefilled controls.
            for (var parameter : path.getPost().getParameters()) {
                if (!Set.of("title", "serviceStartTime", "serviceStopTime", "submissionTime", "conservazioneANorma",
                        "descriptions", "referenceIds", "eventCodes").contains(parameter.getName())) continue;
                Object empty = parameter.getSchema() instanceof ArraySchema ? List.of() : "";
                parameter.setDescription(parameter.getDescription() + " Esempio di formato: "
                        + parameter.getExample() + ". Predefinito vuoto: nessun valore SOAP.");
                parameter.setExample(empty);
                if (parameter.getSchema() != null) {
                    parameter.getSchema().setExample(empty);
                }
            }
        };
    }

    @Autowired
	private CustomSwaggerCFG customOpenapi;

    @Bean
    public OpenApiCustomizer disableAdditionalRequestProperties() {

        final List<String> required = new ArrayList<>();
		required.add("file");
        required.add("requestBody");

        return openApi -> {

            // Populating info section.
            openApi.getInfo().setTitle(customOpenapi.getTitle());
            openApi.getInfo().setVersion(customOpenapi.getVersion());
            openApi.getInfo().setDescription(customOpenapi.getDescription());
            openApi.getInfo().setTermsOfService(customOpenapi.getTermsOfService());

            // Adding contact to info section
            final Contact contact = new Contact();
            contact.setName(customOpenapi.getContactName());
            contact.setUrl(customOpenapi.getContactUrl());
            contact.setEmail(customOpenapi.getContactMail());
            openApi.getInfo().setContact(contact);

            // Adding extensions
            openApi.getInfo().addExtension("x-api-id", customOpenapi.getApiId());
            openApi.getInfo().addExtension("x-summary", customOpenapi.getApiSummary());

            for (final Server server : openApi.getServers()) {
                final Pattern pattern = Pattern.compile("^https://.*");
                if (!pattern.matcher(server.getUrl()).matches()) {
                    server.addExtension("x-sandbox", true);
                }
            }

            openApi.getComponents().getSchemas().values().forEach(schema -> {
				schema.setAdditionalProperties(false);
			});
 
        };
    }

    /**
     * Disable additional properties on every response object
     * @return The {@link OpenApiCustomiser} instance
     */
    @Bean
    public OpenApiCustomizer disableAdditionalResponseProperties() {
        return openApi -> openApi.getComponents().
            getSchemas().
            values().
            forEach( s -> s.setAdditionalProperties(false));
    }

}
