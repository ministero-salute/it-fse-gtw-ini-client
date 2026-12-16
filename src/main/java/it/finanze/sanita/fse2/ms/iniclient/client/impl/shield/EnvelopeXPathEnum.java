package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum EnvelopeXPathEnum {
	
		QMP1_ADHOC_QUERY(
		    "//*[local-name()='AdhocQuery']"
		),

		PIT7_AUTHNSTATEMENT(
		    "//*[local-name()='AuthnStatement']"
		),

		PFA15_REPOSITORY_UNIQUE_ID(
				"//*[local-name()='Slot' and @name='repositoryUniqueId']"
			),


		R74_DOCUMENTENTRY_PATIENTID_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427']"
		    + "/*[local-name()='Name']"
		),

		R81_DOCUMENTENTRY_UNIQUEID_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab']"
		    + "/*[local-name()='Name']"
		),

		R104_SUBMISSIONSET_PATIENTID_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832']"
		    + "/*[local-name()='Name']"
		),

		R110_SUBMISSIONSET_SOURCEID_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8']"
		    + "/*[local-name()='Name']"
		),

		R116_SUBMISSIONSET_UNIQUEID_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8']"
		    + "/*[local-name()='Name']"
		),

	R14_SLOT_VALUE(
		    "(//*[local-name()='Slot']/*[local-name()='ValueList']/*[local-name()='Value'])[1]"
		),

		R16_DOCUMENTENTRY_HASH(
		    "//*[local-name()='Slot' and @name='hash']/*[local-name()='ValueList']/*[local-name()='Value']"
		),

		R18_DOCUMENTENTRY_REPOSITORYUNIQUEID(
		    "//*[local-name()='Slot' and @name='repositoryUniqueId']/*[local-name()='ValueList']/*[local-name()='Value']"
		),

		R19_DOCUMENTENTRY_SIZE(
		    "//*[local-name()='Slot' and @name='size']/*[local-name()='ValueList']/*[local-name()='Value']"
		),

		R20_DOCUMENTENTRY_SOURCEPATIENTID(
		    "//*[local-name()='Slot' and @name='sourcePatientId']/*[local-name()='ValueList']/*[local-name()='Value']"
		),

		R63_DOCUMENTENTRY_CLASSCODE(
		    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']"
		),

		R64_DOCUMENTENTRY_CONFIDENTIALITYCODE(
		    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f']"
		),

		R65_DOCUMENTENTRY_FORMATCODE(
		    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']"
		),

		R66_DOCUMENTENTRY_HEALTHCAREFACILITYCODE(
		    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']"
		),

		R67_DOCUMENTENTRY_PRACTICESETTINGCODE(
		    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']"
		),

		R68_DOCUMENTENTRY_TYPECODE(
		    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f0306f51-975f-434e-a61c-c59651d33983']"
		),

		R83_DOCUMENTENTRY_PATIENTID(
		    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427']"
		),

		R84_DOCUMENTENTRY_UNIQUEID(
		    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab']"
		),
	R26_CLASSCODE_DISPLAY_NAME(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R31_CONFIDENTIALITYCODE_DISPLAY_NAME(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R36_EVENTCODELIST_DISPLAY_NAME(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R41_FORMATCODE_DISPLAY_NAME(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R46_HEALTHCAREFACILITYCODE_DISPLAY_NAME(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R51_PRACTICESETTINGCODE_DISPLAY_NAME(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R56_TYPECODE_DISPLAY_NAME(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:f0306f51-975f-434e-a61c-c59651d33983']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R69_DOCUMENTENTRY_PATIENTID_DISPLAY_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R76_DOCUMENTENTRY_UNIQUEID_DISPLAY_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R92_SUBMISSIONSET_CONTENTTYPECODE_DISPLAY_NAME(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:aa543740-bdda-424e-8c96-df4873be8500']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R99_SUBMISSIONSET_PATIENTID_DISPLAY_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:6b5aea1a-874d-4603-a4bc-96a0a7b38446']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R105_SUBMISSIONSET_SOURCEID_DISPLAY_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),

		R111_SUBMISSIONSET_UNIQUEID_DISPLAY_NAME(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8']"
		    + "/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
		),
	R8_ASSOCIATION_CLASSIFICATION_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationNode='urn:uuid:a54d6aa5-d40d-43f9-88c5-b4633d873bdd']"
		    + "/@objectType"
		),
	R23_DOCUMENTENTRY_AUTHOR_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']"
		    + "/@objectType"
		),

		R29_DOCUMENTENTRY_CLASSCODE_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']"
		    + "/@objectType"
		),

		R34_DOCUMENTENTRY_CONFIDENTIALITYCODE_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f']"
		    + "/@objectType"
		),

		R39_DOCUMENTENTRY_EVENTCODELIST_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4']"
		    + "/@objectType"
		),

		R44_DOCUMENTENTRY_FORMATCODE_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']"
		    + "/@objectType"
		),

		R49_DOCUMENTENTRY_HEALTHCAREFACILITYCODE_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']"
		    + "/@objectType"
		),

		R54_DOCUMENTENTRY_PRACTICESETTINGCODE_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']"
		    + "/@objectType"
		),

		R59_DOCUMENTENTRY_TYPECODE_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:f0306f51-975f-434e-a61c-c59651d33983']"
		    + "/@objectType"
		),

		R72_DOCUMENTENTRY_PATIENTID_OBJECTTYPE(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427']"
		    + "/@objectType"
		),

		R79_DOCUMENTENTRY_UNIQUEID_OBJECTTYPE(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab']"
		    + "/@objectType"
		),

		R86_SUBMISSIONSET_OBJECTTYPE(
		    "//*[local-name()='RegistryPackage']"
		    + "/@objectType"
		),

		R90_SUBMISSIONSET_AUTHOR_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']"
		    + "/@objectType"
		),

		R95_SUBMISSIONSET_CONTENTTYPECODE_OBJECTTYPE(
		    "//*[local-name()='Classification'"
		    + " and @classificationScheme='urn:uuid:aa543740-bdda-424e-8c96-df4873be8500']"
		    + "/@objectType"
		),

		R102_SUBMISSIONSET_PATIENTID_OBJECTTYPE(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:6b5aea1a-874d-4603-a4bc-96a0a7b38446']"
		    + "/@objectType"
		),

		R108_SUBMISSIONSET_SOURCEID_OBJECTTYPE(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832']"
		    + "/@objectType"
		),

		R114_SUBMISSIONSET_UNIQUEID_OBJECTTYPE(
		    "//*[local-name()='ExternalIdentifier'"
		    + " and @identificationScheme='urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8']"
		    + "/@objectType"
		),

		R10_EXTRINSICOBJECT_OBJECTTYPE(
		    "//*[local-name()='ExtrinsicObject']"
		    + "/@objectType"
		),
		
	PIT14_SUBJECT_ID_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xacml:1.0:subject:subject-id']"
	    + "/*[local-name()='AttributeValue']"
	),

	PIT17_ACTION_ID_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xacml:1.0:action:action-id']"
	    + "/*[local-name()='AttributeValue']"
	),

	PIT19_LOCALITY_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xspa:1.0:environment:locality']"
	    + "/*[local-name()='AttributeValue']"
	),

	PIT22_TYPE_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xspa:1.0:resource:hl7:type']"
	    + "/*[local-name()='AttributeValue']"
	),

	PIT25_PURPOSE_OF_USE_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xspa:1.0:subject:purposeofuse']"
	    + "/*[local-name()='AttributeValue']"
	),

	PIT27_ORGANIZATION_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xspa:1.0:subject:organization']"
	    + "/*[local-name()='AttributeValue']"
	),

	PIT30_RESOURCE_ID_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
	    + "/*[local-name()='AttributeValue']"
	),

	PIT32_CONSENT_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xspa:1.0:resource:patient:consent']"
	    + "/*[local-name()='AttributeValue']"
	),

	PIT36_ROLE_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xacml:2.0:subject:role']"
	    + "/*[local-name()='AttributeValue']"
	),

	PIT38_ORGANIZATION_ID_VALUES(
	    "//*[local-name()='Attribute'"
	    + " and @Name='urn:oasis:names:tc:xspa:1.0:subject:organization-id']"
	    + "/*[local-name()='AttributeValue']"
	),
	REPOSITORY_UNIQUE_ID(
	    "//*[local-name()='Slot' and @name='repositoryUniqueId']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	AUTHOR_PERSON(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']"
	    + "/*[local-name()='Slot' and @name='authorPerson']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	CLASSCODE_CODING_SCHEME(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']"
	    + "/*[local-name()='Slot' and @name='codingScheme']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	CLASSCODE(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']"
	    + "/@nodeRepresentation"
	),

	CONFIDENTIALITY_CODING_SCHEME(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f']"
	    + "/*[local-name()='Slot' and @name='codingScheme']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	EVENTCODELIST_CODING_SCHEME(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4']"
	    + "/*[local-name()='Slot' and @name='codingScheme']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	FORMATCODE_CODING_SCHEME(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']"
	    + "/*[local-name()='Slot' and @name='codingScheme']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	FORMATCODE(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']"
	    + "/@nodeRepresentation"
	),

	HEALTHCAREFACILITY_CODING_SCHEME(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']"
	    + "/*[local-name()='Slot' and @name='codingScheme']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	HEALTHCAREFACILITY_CODE(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']"
	    + "/@nodeRepresentation"
	),

	PRACTICESETTING_CODING_SCHEME(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']"
	    + "/*[local-name()='Slot' and @name='codingScheme']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	PRACTICESETTING_CODE(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']"
	    + "/@nodeRepresentation"
	),

	TYPECODE(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:f0306f51-975f-434e-a61c-c59651d33983']"
	    + "/@nodeRepresentation"
	),

	UNIQUE_ID(
	    "//*[local-name()='ExternalIdentifier'"
	    + " and @identificationScheme='urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab']"
	    + "/@value"
	),

	CONTENTTYPE_CODING_SCHEME(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:aa543740-bdda-424e-8c96-df4873be8500']"
	    + "/*[local-name()='Slot' and @name='codingScheme']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	CONTENTTYPE_CODE(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:aa543740-bdda-424e-8c96-df4873be8500']"
	    + "/@nodeRepresentation"
	),

	SOURCE_ID(
	    "//*[local-name()='ExternalIdentifier'"
	    + " and @identificationScheme='urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832']"
	    + "/@value"
	),

	CODELIST(
	    "//*[local-name()='Classification'"
	    + " and @classificationScheme='urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4']"
	    + "/@nodeRepresentation"
	),

	HASH(
	    "//*[local-name()='Slot' and @name='hash']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),

	SIZE(
	    "//*[local-name()='Slot' and @name='size']"
	    + "/*[local-name()='ValueList']"
	    + "/*[local-name()='Value']"
	),
	SAML_SUBJECT("//*[local-name()='Subject']"),
	SAML_NAME_ID("//*[local-name()='NameID']"),
	SAML_SUBJECT_EVALUATE("string(//*[local-name()='Subject'])"),
		SAML_NAME_ID_EVALUATE(
		    "string(//*[local-name()='NameID'])"
		),
	SAML_ATTRIBUTE_STATEMENT(
		    "/S:Envelope/S:Header"
		    + "/wsse:Security"
		    + "/saml2:Assertion"
		    + "/saml2:AttributeStatement"
		),
	SAML_CONSENT(
		    "//*[local-name()='Attribute' "
		    + "and @Name='urn:oasis:names:tc:xspa:1.0:resource:patient:consent']"
		    + "/*[local-name()='AttributeValue']"
		),
	SAML_PURPOSE_OF_USE(
	    "//*[local-name()='Attribute' "
	    + "and @Name='urn:oasis:names:tc:xspa:1.0:subject:purposeofuse']"
	    + "/*[local-name()='AttributeValue']"
	),
	SOURCE_PATIENT_ID(
		    "/S:Envelope/S:Body" +
		    "/ns3:SubmitObjectsRequest" +
		    "/rim:RegistryObjectList" +
		    "/rim:ExtrinsicObject" +
		    "/rim:Slot[@name='sourcePatientId']" +
		    "/rim:ValueList" +
		    "/rim:Value"
		),
	SAML_RESOURCE_ID_EVALUATE(
		    "//*[local-name()='Attribute' "
		    + "and @Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
		    + "/*[local-name()='AttributeValue']"
		),
	SAML_RESOURCE_ID_1(
		    "//*[local-name()='Attribute' "
		    + "and @Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
		),

		SAML_RESOURCE_ID_2(
		    "//*[local-name()='Attribute' "
		    + "and @Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
		    + "/*"
		),

		SAML_RESOURCE_ID_3(
		    "//*[local-name()='Attribute' "
		    + "and @Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
		    + "/*[local-name()='AttributeValue']"
		),

		SAML_RESOURCE_ID_4(
		    "//saml2:Attribute[@Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
		    + "/saml2:AttributeValue"
		),

		SAML_RESOURCE_ID_5(
		    "//*[contains(@Name,'resource-id')]"
		    + "/*[local-name()='AttributeValue']"
		),

		SAML_RESOURCE_ID_6(
		    "//*[contains(@Name,'resource-id')]"
		),

		SAML_RESOURCE_ID_7(
		    "//*[local-name()='AttributeValue'"
		    + " and contains(text(),'ISO')]"
		),

		SAML_RESOURCE_ID_8(
		    "//*[local-name()='Attribute']"
		    + "[@Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
		    + "/node()"
		),

		SAML_RESOURCE_ID_9(
		    "//*[local-name()='AttributeValue'"
		    + " and ancestor::*[@Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']]"
		),

		SAML_RESOURCE_ID_10(
		    "//*[@Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
		    + "/*[local-name()='AttributeValue']"
		),

	SAML_RESOURCE_ID_MUTATE(
		    "//*[local-name()='Attribute' "
		    + "and @Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
		    + "/*[local-name()='AttributeValue']"
		),
	DOCUMENT_ENTRY_PATIENT_ID(
		    "/S:Envelope/S:Body" +
		    "/ns3:SubmitObjectsRequest" +
		    "/rim:RegistryObjectList" +
		    "/rim:ExtrinsicObject" +
		    "/rim:ExternalIdentifier[@id='patientId_1']/@value"
	),
	SUBMISSION_SET_PATIENT_ID(
	    "/S:Envelope/S:Body" +
	    "/ns3:SubmitObjectsRequest" +
	    "/rim:RegistryObjectList" +
	    "/rim:RegistryPackage" +
	    "/rim:ExternalIdentifier[@id='SubmissionSet1_PatientId']/@value"
	),
	SAML_ISSUER(
	    "/S:Envelope/S:Header" +
	    "/wsse:Security" +
	    "/saml2:Assertion" +
	    "/saml2:Issuer"
	),

	// ===== XPath delle assertion aggiunte =====
	SHIELD_SAML_ASSERTION(
	    "//*[local-name()='Security']/*[local-name()='Assertion']"
	),
	SHIELD_SAML_CONDITIONS(
	    "//*[local-name()='Assertion']/*[local-name()='Conditions']"
	),
	SHIELD_SAML_CONDITIONS_NOT_BEFORE(
	    "//*[local-name()='Assertion']/*[local-name()='Conditions']/@NotBefore"
	),
	SHIELD_SAML_CONDITIONS_NOT_ON_OR_AFTER(
	    "//*[local-name()='Assertion']/*[local-name()='Conditions']/@NotOnOrAfter"
	),
	SHIELD_SAML_ASSERTIONS(
	    "//*[local-name()='Assertion' and namespace-uri()='urn:oasis:names:tc:SAML:2.0:assertion']"
	),
	SHIELD_SAML_ATTRIBUTES(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute']"
	),
	SHIELD_SAML_SUBJECT_ID_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xacml:1.0:subject:subject-id']/*[local-name()='AttributeValue']"
	),
	SHIELD_SAML_ACTION_ID_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xacml:1.0:action:action-id']/*[local-name()='AttributeValue']"
	),
	SHIELD_SAML_LOCALITY_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:environment:locality']/*[local-name()='AttributeValue']"
	),
	SHIELD_SAML_HL7_TYPE_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:resource:hl7:type']/*[local-name()='AttributeValue']"
	),
	SHIELD_SAML_PURPOSE_OF_USE_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:subject:purposeofuse']/*[local-name()='AttributeValue']"
	),
	SHIELD_SAML_ORGANIZATION_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:subject:organization']/*[local-name()='AttributeValue']"
	),
	SHIELD_SAML_RESOURCE_ID_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']/*[local-name()='AttributeValue']"
	),
	SHIELD_SAML_CONSENT_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:resource:patient:consent']/*[local-name()='AttributeValue']"
	),
	SHIELD_SAML_ROLE_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xacml:2.0:subject:role']/*[local-name()='AttributeValue']"
	),
	SHIELD_SAML_ORGANIZATION_ID_VALUES(
	    "//*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:subject:organization-id']/*[local-name()='AttributeValue']"
	),
	SHIELD_SIGNATURE(
	    "//*[local-name()='Assertion']/*[local-name()='Signature' and namespace-uri()='http://www.w3.org/2000/09/xmldsig#']"
	),
	SHIELD_SIGNATURE_X509_CERTIFICATE(
	    "//*[local-name()='Signature']/*[local-name()='KeyInfo']/*[local-name()='X509Data']/*[local-name()='X509Certificate']"
	),
	SHIELD_REGISTRY_OBJECT_LIST(
	    "//*[local-name()='SubmitObjectsRequest']/*[local-name()='RegistryObjectList']"
	),
	SHIELD_REGISTRY_OBJECT_LIST_CHILDREN(
	    "//*[local-name()='SubmitObjectsRequest']/*[local-name()='RegistryObjectList']/*"
	),
	SHIELD_EXTRINSIC_OBJECT(
	    "//*[local-name()='ExtrinsicObject']"
	),
	SHIELD_EXTRINSIC_OBJECT_ID(
	    "//*[local-name()='ExtrinsicObject']/@id"
	),
	SHIELD_EXTRINSIC_OBJECT_MIME_TYPE(
	    "//*[local-name()='ExtrinsicObject']/@mimeType"
	),
	SHIELD_EXTRINSIC_OBJECT_STATUS(
	    "//*[local-name()='ExtrinsicObject']/@status"
	),
	SHIELD_REGISTRY_PACKAGE(
	    "//*[local-name()='RegistryPackage']"
	),
	SHIELD_REGISTRY_PACKAGE_ID(
	    "//*[local-name()='RegistryPackage']/@id"
	),
	SHIELD_REGISTRY_PACKAGE_STATUS(
	    "//*[local-name()='RegistryPackage']/@status"
	),
	SHIELD_SUBMISSION_SET_CLASSIFICATION_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationNode='urn:uuid:a54d6aa5-d40d-43f9-88c5-b4633d873bdd']/@classifiedObject"
	),
	SHIELD_HAS_MEMBER_ASSOCIATION(
	    "//*[local-name()='Association' and @associationType='urn:oasis:names:tc:ebxml-regrep:AssociationType:HasMember']"
	),
	SHIELD_HAS_MEMBER_ASSOCIATION_SOURCE_OBJECT(
	    "//*[local-name()='Association' and @associationType='urn:oasis:names:tc:ebxml-regrep:AssociationType:HasMember']/@sourceObject"
	),
	SHIELD_HAS_MEMBER_SUBMISSION_SET_STATUS(
	    "//*[local-name()='Association' and @associationType='urn:oasis:names:tc:ebxml-regrep:AssociationType:HasMember']/*[local-name()='Slot' and @name='SubmissionSetStatus']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_SLOT_CREATION_TIME(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='creationTime']"
	),
	SHIELD_DE_SLOT_CREATION_TIME_VALUES(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='creationTime']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_SLOT_SERVICE_START_TIME(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='serviceStartTime']"
	),
	SHIELD_DE_SLOT_SERVICE_START_TIME_VALUES(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='serviceStartTime']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_SLOT_SERVICE_STOP_TIME(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='serviceStopTime']"
	),
	SHIELD_DE_SLOT_SERVICE_STOP_TIME_VALUES(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='serviceStopTime']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_SLOT_LANGUAGE_CODE(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='languageCode']"
	),
	SHIELD_DE_SLOT_LANGUAGE_CODE_VALUES(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='languageCode']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_SLOT_ADMINISTRATIVE_REQUEST(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ita:2022:administrativeRequest']"
	),
	SHIELD_DE_SLOT_ADMINISTRATIVE_REQUEST_VALUES(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ita:2022:administrativeRequest']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_SLOT_DOCUMENT_SIGNED(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ita:2022:documentSigned']"
	),
	SHIELD_DE_SLOT_DOCUMENT_SIGNED_VALUES(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ita:2022:documentSigned']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_SLOT_SUBJECT_APPLICATION(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ihe:iti:xds:2024:SubjectApplication']"
	),
	SHIELD_DE_SLOT_SUBJECT_APPLICATION_VALUES(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ihe:iti:xds:2024:SubjectApplication']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_SLOT_DESCRIPTION(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ita:2022:description']"
	),
	SHIELD_DE_SLOT_DESCRIPTION_VALUES(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ita:2022:description']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_SLOT_REFERENCE_ID_LIST(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ihe:iti:xds:2013:referenceIdList']"
	),
	SHIELD_HAS_MEMBER_PREVIOUS_VERSION(
	    "//*[local-name()='Association' and @associationType='urn:oasis:names:tc:ebxml-regrep:AssociationType:HasMember']/*[local-name()='Slot' and @name='PreviousVersion']"
	),
	SHIELD_DE_SLOT_REFERENCE_ID_LIST_VALUES(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='urn:ihe:iti:xds:2013:referenceIdList']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_SUBMISSION_TIME(
	    "//*[local-name()='RegistryPackage']/*[local-name()='Slot' and @name='submissionTime']"
	),
	SHIELD_SUBMISSION_TIME_VALUE(
	    "//*[local-name()='RegistryPackage']/*[local-name()='Slot' and @name='submissionTime']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_CLASS_CODE_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']"
	),
	SHIELD_CLASS_CODE_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']/@classifiedObject"
	),
	SHIELD_CLASS_CODE_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']/@nodeRepresentation"
	),
	SHIELD_CLASS_CODE_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_CLASS_CODE_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_CONFIDENTIALITY_CODE_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f']"
	),
	SHIELD_CONFIDENTIALITY_CODE_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f']/@classifiedObject"
	),
	SHIELD_CONFIDENTIALITY_CODE_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f']/@nodeRepresentation"
	),
	SHIELD_CONFIDENTIALITY_CODE_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_CONFIDENTIALITY_CODE_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f4f85eac-e6cb-4883-b524-f2705394840f']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_FORMAT_CODE_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']"
	),
	SHIELD_FORMAT_CODE_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']/@classifiedObject"
	),
	SHIELD_FORMAT_CODE_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']/@nodeRepresentation"
	),
	SHIELD_FORMAT_CODE_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_FORMAT_CODE_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a09d5840-386c-46f2-b5ad-9c3699a4309d']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_EVENT_CODE_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4']"
	),
	SHIELD_EVENT_CODE_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4']/@classifiedObject"
	),
	SHIELD_EVENT_CODE_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4']/@nodeRepresentation"
	),
	SHIELD_EVENT_CODE_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_EVENT_CODE_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:2c6b8cb7-8b2a-4051-b291-b1ae6a575ef4']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_FACILITY_CODE_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']"
	),
	SHIELD_FACILITY_CODE_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']/@classifiedObject"
	),
	SHIELD_FACILITY_CODE_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']/@nodeRepresentation"
	),
	SHIELD_FACILITY_CODE_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_FACILITY_CODE_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f33fb8ac-18af-42cc-ae0e-ed0b0bdb91e1']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_PRACTICE_CODE_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']"
	),
	SHIELD_PRACTICE_CODE_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']/@classifiedObject"
	),
	SHIELD_PRACTICE_CODE_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']/@nodeRepresentation"
	),
	SHIELD_PRACTICE_CODE_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_PRACTICE_CODE_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:cccf5598-8b07-4b77-a05e-ae952c785ead']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_TYPE_CODE_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f0306f51-975f-434e-a61c-c59651d33983']"
	),
	SHIELD_TYPE_CODE_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f0306f51-975f-434e-a61c-c59651d33983']/@classifiedObject"
	),
	SHIELD_TYPE_CODE_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f0306f51-975f-434e-a61c-c59651d33983']/@nodeRepresentation"
	),
	SHIELD_TYPE_CODE_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f0306f51-975f-434e-a61c-c59651d33983']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_TYPE_CODE_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:f0306f51-975f-434e-a61c-c59651d33983']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_DE_AUTHOR_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']"
	),
	SHIELD_DE_AUTHOR_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/@classifiedObject"
	),
	SHIELD_DE_AUTHOR_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/@nodeRepresentation"
	),
	SHIELD_DE_AUTHOR_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_AUTHOR_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_SS_AUTHOR_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']"
	),
	SHIELD_SS_AUTHOR_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/@classifiedObject"
	),
	SHIELD_SS_AUTHOR_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/@nodeRepresentation"
	),
	SHIELD_SS_AUTHOR_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_SS_AUTHOR_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_CONTENT_TYPE_CODE_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:aa543740-bdda-424e-8c96-df4873be8500']"
	),
	SHIELD_CONTENT_TYPE_CODE_CLASSIFIED_OBJECT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:aa543740-bdda-424e-8c96-df4873be8500']/@classifiedObject"
	),
	SHIELD_CONTENT_TYPE_CODE_NODE_REPRESENTATION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:aa543740-bdda-424e-8c96-df4873be8500']/@nodeRepresentation"
	),
	SHIELD_CONTENT_TYPE_CODE_CODING_SCHEME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:aa543740-bdda-424e-8c96-df4873be8500']/*[local-name()='Slot' and @name='codingScheme']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_CONTENT_TYPE_CODE_DISPLAY_NAME(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:aa543740-bdda-424e-8c96-df4873be8500']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_DE_AUTHOR_PERSON(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/*[local-name()='Slot' and @name='authorPerson']"
	),
	SHIELD_DE_AUTHOR_PERSON_VALUES(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/*[local-name()='Slot' and @name='authorPerson']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_AUTHOR_ROLE(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/*[local-name()='Slot' and @name='authorRole']"
	),
	SHIELD_DE_AUTHOR_ROLE_VALUES(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/*[local-name()='Slot' and @name='authorRole']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_AUTHOR_INSTITUTION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/*[local-name()='Slot' and @name='authorInstitution']"
	),
	SHIELD_DE_AUTHOR_INSTITUTION_VALUES(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:93606bcf-9494-43ec-9b4e-a7748d1a838d']/*[local-name()='Slot' and @name='authorInstitution']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_SS_AUTHOR_PERSON(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/*[local-name()='Slot' and @name='authorPerson']"
	),
	SHIELD_SS_AUTHOR_PERSON_VALUES(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/*[local-name()='Slot' and @name='authorPerson']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_SS_AUTHOR_ROLE(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/*[local-name()='Slot' and @name='authorRole']"
	),
	SHIELD_SS_AUTHOR_ROLE_VALUES(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/*[local-name()='Slot' and @name='authorRole']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_SS_AUTHOR_INSTITUTION(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/*[local-name()='Slot' and @name='authorInstitution']"
	),
	SHIELD_SS_AUTHOR_INSTITUTION_VALUES(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:a7058bb9-b4e4-4307-ba5b-e3f0ab85e12d']/*[local-name()='Slot' and @name='authorInstitution']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_PATIENT_ID(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427']"
	),
	SHIELD_DE_PATIENT_ID_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427']/@value"
	),
	SHIELD_DE_PATIENT_ID_NAME(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427']/*[local-name()='Name']"
	),
	SHIELD_DE_PATIENT_ID_NAME_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:58a6f841-87b3-4a3e-92fd-a8ffeff98427']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_DE_UNIQUE_ID(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab']"
	),
	SHIELD_DE_UNIQUE_ID_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab']/@value"
	),
	SHIELD_DE_UNIQUE_ID_NAME(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab']/*[local-name()='Name']"
	),
	SHIELD_DE_UNIQUE_ID_NAME_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:2e82c1f6-a085-4c72-9da3-8640a32e42ab']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_SS_PATIENT_ID(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:6b5aea1a-874d-4603-a4bc-96a0a7b38446']"
	),
	SHIELD_SS_PATIENT_ID_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:6b5aea1a-874d-4603-a4bc-96a0a7b38446']/@value"
	),
	SHIELD_SS_PATIENT_ID_NAME(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:6b5aea1a-874d-4603-a4bc-96a0a7b38446']/*[local-name()='Name']"
	),
	SHIELD_SS_PATIENT_ID_NAME_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:6b5aea1a-874d-4603-a4bc-96a0a7b38446']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_SS_SOURCE_ID(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832']"
	),
	SHIELD_SS_SOURCE_ID_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832']/@value"
	),
	SHIELD_SS_SOURCE_ID_NAME(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832']/*[local-name()='Name']"
	),
	SHIELD_SS_SOURCE_ID_NAME_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:554ac39e-e3fe-47fe-b233-965d2a147832']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_SS_UNIQUE_ID(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8']"
	),
	SHIELD_SS_UNIQUE_ID_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8']/@value"
	),
	SHIELD_SS_UNIQUE_ID_NAME(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8']/*[local-name()='Name']"
	),
	SHIELD_SS_UNIQUE_ID_NAME_VALUE(
	    "//*[local-name()='ExternalIdentifier' and @identificationScheme='urn:uuid:96fdda7c-d067-4183-912e-bf5ee74998a8']/*[local-name()='Name']/*[local-name()='LocalizedString']/@value"
	),
	SHIELD_DE_SOURCE_PATIENT_ID(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='sourcePatientId']"
	),
	SHIELD_DE_SOURCE_PATIENT_ID_VALUE(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='sourcePatientId']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_REPOSITORY_UNIQUE_ID_VALUE(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='repositoryUniqueId']/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_DE_HASH(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='hash']"
	),
	SHIELD_DE_SIZE(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='size']"
	),
	SHIELD_DE_REPOSITORY_UNIQUE_ID(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='repositoryUniqueId']"
	),
	SHIELD_ALL_SLOTS(
	    "//*[local-name()='Slot']"
	),
	SHIELD_SAML_SUBJECT_APPLICATION_ID_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='SubjectApplicationId']"
	),
	SHIELD_SAML_SUBJECT_AUTHENTICATOR_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='SubjectAuthenticator']"
	),
	SHIELD_SAML_ASSERTION_ELEMENT(
	    "//*[local-name()='Security']/*[local-name()='Assertion']"
	),
	SHIELD_EXTRINSIC_OBJECT_SLOT_LANGUAGE_CODE(
	    "//*[local-name()='ExtrinsicObject']/*[local-name()='Slot' and @name='languageCode']"
	),
	SHIELD_SUBMIT_OBJECTS_REQUEST(
	    "//*[local-name()='Body']/*[local-name()='SubmitObjectsRequest']"
	),
	SHIELD_WSA_ACTION(
	    "//*[local-name()='Header']/*[local-name()='Action']"
	),
	SHIELD_REMOVE_OBJECTS_REQUEST(
	    "//*[local-name()='Body']/*[local-name()='RemoveObjectsRequest']"
	),
	SHIELD_REMOVE_OBJECT_REF_LIST(
	    "//*[local-name()='Body']/*[local-name()='RemoveObjectsRequest']/*[local-name()='ObjectRefList']"
	),
	SHIELD_REMOVE_OBJECT_REFS(
	    "//*[local-name()='Body']/*[local-name()='RemoveObjectsRequest']/*[local-name()='ObjectRefList']/*[local-name()='ObjectRef']"
	),
	SHIELD_ADHOC_QUERY_REQUEST(
	    "//*[local-name()='Body']/*[local-name()='AdhocQueryRequest']"
	),
	SHIELD_RESPONSE_OPTION(
	    "//*[local-name()='AdhocQueryRequest']/*[local-name()='ResponseOption']"
	),
	SHIELD_RESPONSE_OPTION_RETURN_TYPE(
	    "//*[local-name()='AdhocQueryRequest']/*[local-name()='ResponseOption']/@returnType"
	),
	SHIELD_ADHOC_QUERY(
	    "//*[local-name()='AdhocQueryRequest']/*[local-name()='AdhocQuery']"
	),
	SHIELD_ADHOC_QUERY_ID(
	    "//*[local-name()='AdhocQueryRequest']/*[local-name()='AdhocQuery']/@id"
	),
	SHIELD_ADHOC_QUERY_HOME(
	    "//*[local-name()='AdhocQueryRequest']/*[local-name()='AdhocQuery']/@home"
	),
	SHIELD_ADHOC_QUERY_SLOTS(
	    "//*[local-name()='AdhocQueryRequest']/*[local-name()='AdhocQuery']/*[local-name()='Slot']"
	),
	SHIELD_ADHOC_QUERY_FIRST_SLOT_VALUE(
	    "(//*[local-name()='AdhocQueryRequest']/*[local-name()='AdhocQuery']/*[local-name()='Slot'])[1]/*[local-name()='ValueList']/*[local-name()='Value']"
	),
	SHIELD_ADHOC_QUERY_FIRST_SLOT_VALUE_LIST(
	    "(//*[local-name()='AdhocQueryRequest']/*[local-name()='AdhocQuery']/*[local-name()='Slot'])[1]/*[local-name()='ValueList']"
	),
	SHIELD_ADHOC_QUERY_OBJECT_REFS(
	    "//*[local-name()='AdhocQueryRequest']//*[local-name()='ObjectRef']"
	),
	SHIELD_REGISTRY_OBJECT_LIST_NODE_CLASSIFICATIONS(
	    "//*[local-name()='SubmitObjectsRequest']/*[local-name()='RegistryObjectList']/*[local-name()='Classification' and @classificationNode]"
	),
	SHIELD_SUBMISSION_SET_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationNode='urn:uuid:a54d6aa5-d40d-43f9-88c5-b4633d873bdd']"
	),
	SHIELD_SUBMISSION_SET_CLASSIFICATION_NODE(
	    "//*[local-name()='SubmitObjectsRequest']/*[local-name()='RegistryObjectList']/*[local-name()='Classification' and @classificationNode]/@classificationNode"
	),
	SHIELD_SUBMISSION_SET_CLASSIFICATION_ID(
	    "//*[local-name()='Classification' and @classificationNode='urn:uuid:a54d6aa5-d40d-43f9-88c5-b4633d873bdd']/@id"
	),
	SHIELD_SUBMIT_OBJECTS_REQUEST_SLOTS(
	    "//*[local-name()='SubmitObjectsRequest']//*[local-name()='Slot']"
	),
	SHIELD_SUBMIT_OBJECTS_REQUEST_CLASSIFICATIONS(
	    "//*[local-name()='SubmitObjectsRequest']//*[local-name()='Classification']"
	),
	SHIELD_DE_LIMITED_METADATA_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationNode='urn:uuid:ab9b591b-83ab-4d03-8f5d-f93b1fb92e85']"
	),
	SHIELD_SS_LIMITED_METADATA_CLASSIFICATION(
	    "//*[local-name()='Classification' and @classificationNode='urn:uuid:5003a9db-8d8d-49e6-bf0c-990e34ac7707']"
	),
	SHIELD_REGISTRY_PACKAGES(
	    "//*[local-name()='SubmitObjectsRequest']/*[local-name()='RegistryObjectList']/*[local-name()='RegistryPackage']"
	),
	SHIELD_REGISTRY_OBJECT_LIST_NODE(
	    "//*[local-name()='SubmitObjectsRequest']/*[local-name()='RegistryObjectList']"
	),
	SHIELD_ASSOCIATIONS(
	    "//*[local-name()='SubmitObjectsRequest']/*[local-name()='RegistryObjectList']/*[local-name()='Association']"
	),
	SHIELD_PIT10_ORGANIZATION_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:subject:organization']"
	),
	SHIELD_SUBMIT_OBJECTS_REQUEST_EXTERNAL_IDENTIFIERS(
	    "//*[local-name()='SubmitObjectsRequest']//*[local-name()='ExternalIdentifier']"
	),
	SHIELD_CLASS_CODE_CODING_SCHEME_SLOT(
	    "//*[local-name()='Classification' and @classificationScheme='urn:uuid:41a5887f-8865-4c09-adf7-e362475b143a']/*[local-name()='Slot' and @name='codingScheme']"
	),
	SHIELD_HAS_MEMBER_SUBMISSION_SET_STATUS_SLOT(
	    "//*[local-name()='Association' and @associationType='urn:oasis:names:tc:ebxml-regrep:AssociationType:HasMember']/*[local-name()='Slot' and @name='SubmissionSetStatus']"
	),
	SHIELD_PIT2_ROLE_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xacml:2.0:subject:role']"
	),
	SHIELD_PIT2_SUBJECT_ID_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xacml:1.0:subject:subject-id']"
	),
	SHIELD_PIT2_PURPOSE_OF_USE_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:subject:purposeofuse']"
	),
	SHIELD_PIT2_ORGANIZATION_ID_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:subject:organization-id']"
	),
	SHIELD_PIT2_RESOURCE_ID_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xacml:1.0:resource:resource-id']"
	),
	SHIELD_PIT2_ACTION_ID_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xacml:1.0:action:action-id']"
	),
	SHIELD_PIT2_HL7_TYPE_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:resource:hl7:type']"
	),
	SHIELD_PIT2_LOCALITY_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:environment:locality']"
	),
	SHIELD_PIT2_CONSENT_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='urn:oasis:names:tc:xspa:1.0:resource:patient:consent']"
	),
	SHIELD_PIT2_SUBJECT_APPLICATION_ID_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='SubjectApplicationId']"
	),
	SHIELD_PIT2_SUBJECT_APPLICATION_VENDOR_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='SubjectApplicationVendor']"
	),
	SHIELD_PIT2_SUBJECT_APPLICATION_VERSION_ATTRIBUTE(
	    "//*[local-name()='AttributeStatement']/*[local-name()='Attribute' and @Name='SubjectApplicationVersion']"
	);
    private final String expression;
}