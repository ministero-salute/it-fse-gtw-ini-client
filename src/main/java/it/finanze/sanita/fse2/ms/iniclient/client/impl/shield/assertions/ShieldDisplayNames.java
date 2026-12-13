package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions;

import java.util.Map;
import java.util.Set;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Display name ammessi per i codici delle Classification, usati dalle regole "Wrong format data of display name".
 * <p>Per ogni codice sono ammesse tutte le descrizioni presenti nelle enum del dispatcher (comprese quelle di ogni
 * versione di affinity domain) e dell'ini-client. Generato a partire da quelle enum: va riallineato quando cambiano.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ShieldDisplayNames {

	/** Descrizioni ammesse per codice (19 codici). */
	public static final Map<String, Set<String>> CLASS_CODE = Map.ofEntries(
		entry("CER", "Certificato per DGC"),
		entry("CNT", "Documento di controllo"),
		entry("COL", "Collezione documentale"),
		entry("CON", "Documento di consenso"),
		entry("CRT", "Certificato Amministrativo Generico", "Certificato Amministrativo generico"),
		entry("ESE", "Esenzione"),
		entry("LDO", "Lettera di dimissione ospedaliera", "Lettera di dimissione sia ospedaliera, sia non ospedaliera"),
		entry("LET", "Lettera"),
		entry("PDC", "Piano di cura"),
		entry("PRE", "Prestazioni"),
		entry("PRO", "Promemoria"),
		entry("PRS", "Prescrizione"),
		entry("REF", "Referto"),
		entry("RIC", "Richiesta"),
		entry("SUM", "Sommario"),
		entry("TAC", "Taccuino"),
		entry("VAC", "Vaccino"),
		entry("VRB", "Verbale"),
		entry("WOR", "Documento di workflow")
	);

	/** Descrizioni ammesse per codice (3 codici). */
	public static final Map<String, Set<String>> CONFIDENTIALITY_CODE = Map.ofEntries(
		entry("N", "Normal"),
		entry("R", "Restricted"),
		entry("V", "Very Restricted")
	);

	/** Descrizioni ammesse per codice (234 codici). */
	public static final Map<String, Set<String>> EVENT_CODE = Map.ofEntries(
		entry("1001000221103", "Inactivated whole Vibrio cholerae antigen only vaccine product in oral dose form"),
		entry("1011000221100", "Live attenuated Vibrio cholerae antigen only vaccine product in oral dose form"),
		entry("1031000221108", "Human poliovirus antigen-containing vaccine product"),
		entry("1051000221104", "Live attenuated Human poliovirus serotypes 1 and 3 antigens only vaccine product in oral dose form"),
		entry("1052328007", "Streptococcus pneumoniae Danish serotype 4, 6B, 9V, 14, 18C, 19F, and 23F capsular polysaccharide antigens conjugated only vaccine product"),
		entry("1081000221109", "Live attenuated Rotavirus antigen only vaccine product"),
		entry("1101000221104", "Clostridium tetani toxoid antigen-containing vaccine product"),
		entry("1119254000", "Streptococcus pneumoniae Danish serotype 1, 3, 4, 5, 6A, 6B, 7F, 9V, 14, 18C, 19A, 19F, and 23F capsular polysaccharide antigens only vaccine product"),
		entry("1119305005", "SARS-CoV-2 antigen vaccine"),
		entry("1119349007", "SARS-CoV-2 mRNA vaccine"),
		entry("1121000221106", "Live attenuated Yellow fever virus antigen only vaccine product"),
		entry("1131000221109", "Vaccine product containing only inactivated whole Rabies lyssavirus antigen"),
		entry("1157024006", "Inactivated whole SARS-CoV-2 antigen vaccine"),
		entry("1162643001", "SARS-CoV-2 recombinant spike protein antigen vaccine"),
		entry("1181000221105", "Influenza virus antigen only vaccine product"),
		entry("1801000221105", "Streptococcus pneumoniae capsular polysaccharide antigen conjugated only vaccine product"),
		entry("1861000221106", "Bacillus Calmette-Guerin antigen only vaccine product"),
		entry("1981000221108", "Neisseria meningitidis serogroup B antigen only vaccine product"),
		entry("2171000221104", "Salmonella enterica subspecies enterica serovar Typhi capsular polysaccharide unconjugated antigen only vaccine product in parenteral dose form"),
		entry("2221000221107", "Live attenuated Human alphaherpesvirus 3 only vaccine product"),
		entry("28531000087107", "COVID-19 vaccine"),
		entry("29061000087103", "COVID-19 non-replicating viral vector vaccine"),
		entry("37146000", "Typhus vaccine"),
		entry("409568008", "Pentavalent botulinum toxoid vaccine"),
		entry("428601009", "Paratyphoid vaccine"),
		entry("601000221108", "Bordetella pertussis antigen-containing vaccine product"),
		entry("774618008", "Whole cell Bordetella pertussis and Clostridium tetani toxoid adsorbed and Corynebacterium diphtheriae toxoid antigens only vaccine product"),
		entry("775641005", "Clostridium tetani toxoid adsorbed and Corynebacterium diphtheriae toxoid antigens only vaccine product"),
		entry("777725002", "Clostridium tetani toxoid antigen adsorbed only vaccine product"),
		entry("836368004", "Bacteria antigen-containing vaccine product"),
		entry("836369007", "Virus antigen-containing vaccine product"),
		entry("836374004", "Hepatitis B virus antigen-containing vaccine product"),
		entry("836375003", "Hepatitis A virus antigen-containing vaccine product"),
		entry("836377006", "Influenza virus antigen-containing vaccine product"),
		entry("836378001", "Japanese encephalitis virus antigen-containing vaccine product"),
		entry("836379009", "Human papillomavirus antigen-containing vaccine product"),
		entry("836380007", "Haemophilus influenzae type B antigen-containing vaccine product"),
		entry("836381006", "Corynebacterium diphtheriae antigen-containing vaccine product"),
		entry("836382004", "Measles morbillivirus antigen-containing vaccine product"),
		entry("836383009", "Vibrio cholerae antigen-containing vaccine product"),
		entry("836384003", "Bacillus anthracis antigen-containing vaccine product"),
		entry("836385002", "Yellow fever virus antigen-containing vaccine product"),
		entry("836387005", "Rotavirus antigen-containing vaccine product"),
		entry("836388000", "Rubella virus antigen-containing vaccine product"),
		entry("836389008", "Vaccinia virus antigen-containing vaccine product"),
		entry("836390004", "Salmonella enterica subspecies enterica serovar Typhi antigen-containing vaccine product"),
		entry("836393002", "Rabies lyssavirus antigen-containing vaccine product"),
		entry("836397001", "Coxiella burnetii antigen-containing vaccine product"),
		entry("836398006", "Streptococcus pneumoniae antigen-containing vaccine product"),
		entry("836401009", "Neisseria meningitidis antigen-containing vaccine product"),
		entry("836402002", "Bacillus Calmette-Guerin antigen-containing vaccine product"),
		entry("836403007", "Tick-borne encephalitis virus antigen-containing vaccine product"),
		entry("836495005", "Human alphaherpesvirus 3 antigen-containing vaccine product"),
		entry("836498007", "Mumps orthorubulavirus antigen-containing vaccine product"),
		entry("836500008", "Haemophilus influenzae type B and Neisseria meningitidis serogroup C antigens only vaccine product"),
		entry("840549009", "Yersinia pestis antigen-containing vaccine product"),
		entry("840563003", "Dengue virus antigen-containing vaccine product"),
		entry("840599008", "Borrelia burgdorferi antigen-containing vaccine product"),
		entry("863911006", "Clostridium tetani antigen-containing vaccine product"),
		entry("871726005", "Rabies lyssavirus antigen only vaccine product"),
		entry("871737006", "Mumps orthorubulavirus antigen only vaccine product"),
		entry("871738001", "Live attenuated Mumps orthorubulavirus antigen only vaccine product"),
		entry("871739009", "Human poliovirus antigen only vaccine product"),
		entry("871740006", "Inactivated whole Human poliovirus antigen only vaccine product"),
		entry("871742003", "Clostridium tetani antigen only vaccine product"),
		entry("871751006", "Hepatitis A virus antigen only vaccine product"),
		entry("871759008", "Acellular Bordetella pertussis only vaccine product"),
		entry("871764007", "Haemophilus influenzae type b antigen only vaccine product"),
		entry("871765008", "Measles morbillivirus antigen only vaccine product"),
		entry("871768005", "Influenza virus antigen only vaccine product in nasal dose form"),
		entry("871772009", "Influenza A virus subtype H1N1 antigen only vaccine product"),
		entry("871803007", "Hepatitis A and Hepatitis B virus antigens only vaccine product"),
		entry("871804001", "Hepatitis A virus and Salmonella enterica subspecies enterica serovar Typhi antigens only vaccine product"),
		entry("871806004", "Haemophilus influenzae type B and Hepatitis B virus antigens only vaccine product"),
		entry("871826000", "Clostridium tetani and Corynebacterium diphtheriae antigens only vaccine product"),
		entry("871831003", "Measles morbillivirus and Mumps orthorubulavirus and Rubella virus antigens only vaccine product"),
		entry("871837004", "Clostridium tetani and Corynebacterium diphtheriae and Human poliovirus antigens only vaccine product"),
		entry("871839001", "Bordetella pertussis and Clostridium tetani and Corynebacterium diphtheriae and Haemophilus influenzae type B antigens only vaccine product"),
		entry("871866001", "Neisseria meningitidis serogroup C only vaccine product"),
		entry("871871008", "Neisseria meningitidis serogroup A and C only vaccine product"),
		entry("871873006", "Neisseria meningitidis serogroup A, C, W135 and Y only vaccine product"),
		entry("871875004", "Bordetella pertussis and Clostridium tetani and Corynebacterium diphtheriae antigens only vaccine product"),
		entry("871876003", "Acellular Bordetella pertussis and Clostridium tetani and Corynebacterium diphtheriae antigens only vaccine product"),
		entry("871878002", "Bordetella pertussis and Clostridium tetani and Corynebacterium diphtheriae and Human poliovirus antigens only vaccine product"),
		entry("871887006", "Bordetella pertussis and Clostridium tetani and Corynebacterium diphtheriae and Haemophilus influenzae type B and Human poliovirus antigens only vaccine product"),
		entry("871889009", "Acellular Bordetella pertussis and Corynebacterium diphtheriae and Hepatitis B virus and inactivated whole Human poliovirus antigens only vaccine product"),
		entry("871895005", "Bordetella pertussis and Clostridium tetani and Corynebacterium diphtheriae and Haemophilus influenzae type B and Hepatitis B virus and Human poliovirus antigens only vaccine product"),
		entry("871908002", "Human alphaherpesvirus 3 and Measles morbillivirus and Mumps orthorubulavirus and Rubella virus antigens only vaccine product"),
		entry("871918007", "Rickettsia antigen-containing vaccine product"),
		entry("871921009", "Staphylococcus toxoid vaccine"),
		entry("90768-3", "Analisi sangue donatore"),
		entry("921000221108", "Neisseria meningitidis antigen only vaccine product"),
		entry("94503-0", "Test Sierologico quantitativo"),
		entry("96118-5", "Test Sierologico qualitativo"),
		entry("971000221109", "Live attenuated Salmonella enterica subspecies enterica serovar Typhi antigen only vaccine product in oral dose form"),
		entry("981000221107", "Streptococcus pneumoniae antigen only vaccine product"),
		entry("J07AC", "Anthrax vaccines"),
		entry("J07AC01", "anthrax antigen"),
		entry("J07AD", "Brucellosis vaccines"),
		entry("J07AD01", "brucella antigen"),
		entry("J07AE", "Cholera vaccines"),
		entry("J07AE01", "cholera, inactivated, whole cell"),
		entry("J07AE02", "cholera, live attenuated"),
		entry("J07AE51", "cholera, combinations with typhoid vaccine, inactivated, whole cell"),
		entry("J07AF", "Diphtheria vaccines"),
		entry("J07AF01", "diphtheria toxoid"),
		entry("J07AG", "Haemophilus influenzae B vaccines"),
		entry("J07AG01", "haemophilus influenzae B, purified antigen conjugated"),
		entry("J07AG51", "haemophilus influenzae B, combinations with toxoids"),
		entry("J07AG52", "haemophilus influenzae B, combinations with pertussis and toxoids"),
		entry("J07AG53", "haemophilus influenzae B, combinations with meningococcus C, conjugated"),
		entry("J07AG54", "haemophilus influenza B, combinations with meningococcus C,Y, conjugated"),
		entry("J07AH", "Meningococcal vaccines"),
		entry("J07AH01", "meningococcus A, purified polysaccharides antigen"),
		entry("J07AH02", "other meningococcal monovalent purified polysaccharides antigen"),
		entry("J07AH03", "meningococcus A,C, bivalent purified polysaccharides antigen"),
		entry("J07AH04", "meningococcus A,C,Y,W-135, tetravalent purified polysaccharides antigen"),
		entry("J07AH05", "other meningococcal polyvalent purified polysaccharides antigen"),
		entry("J07AH06", "meningococcus B, outer membrane vesicle vaccine"),
		entry("J07AH07", "meningococcus C, purified polysaccharides antigen conjugated"),
		entry("J07AH08", "meningococcus A,C,Y,W-135, tetravalent purified polysaccharides antigen conjugated"),
		entry("J07AH09", "meningococcus B, multicomponent vaccine"),
		entry("J07AH10", "meningococcus A, purified polysaccharides antigen conjugated"),
		entry("J07AH11", "meningococcus A,B,C,Y,W-135, pentavalent purified polysaccharides antigen conjugated and factor H binding protein"),
		entry("J07AJ", "Pertussis vaccines"),
		entry("J07AJ01", "pertussis, inactivated, whole cell"),
		entry("J07AJ02", "pertussis, purified antigen"),
		entry("J07AJ51", "pertussis, inactivated, whole cell, combinations with toxoids"),
		entry("J07AJ52", "pertussis, purified antigen, combinations with toxoids"),
		entry("J07AK", "Plague vaccines"),
		entry("J07AK01", "plague, inactivated, whole cell"),
		entry("J07AL", "Pneumococcal vaccines"),
		entry("J07AL01", "pneumococcus, purified polysaccharides antigen"),
		entry("J07AL02", "pneumococcus, purified polysaccharides antigen conjugated"),
		entry("J07AL52", "pneumococcus purified polysaccharides antigen and haemophilus influenzae, conjugated"),
		entry("J07AM", "Tetanus vaccines"),
		entry("J07AM01", "tetanus toxoid"),
		entry("J07AM51", "tetanus toxoid, combinations with diphtheria toxoid"),
		entry("J07AM52", "tetanus toxoid, combinations with tetanus immunoglobulin"),
		entry("J07AN", "Tuberculosis vaccines"),
		entry("J07AN01", "tuberculosis, live attenuated"),
		entry("J07AP", "Typhoid vaccines"),
		entry("J07AP01", "typhoid, oral, live attenuated"),
		entry("J07AP02", "typhoid, inactivated, whole cell"),
		entry("J07AP03", "typhoid, purified polysaccharide antigen"),
		entry("J07AP10", "typhoid, combinations with paratyphi types"),
		entry("J07AR", "Typhus (exanthematicus) vaccines"),
		entry("J07AR01", "typhus exanthematicus, inactivated, whole cell"),
		entry("J07AX", "Other bacterial vaccines"),
		entry("J07AX01", "leptospira vaccines"),
		entry("J07BA", "Encephalitis vaccines"),
		entry("J07BA01", "encephalitis, tick borne, inactivated, whole virus"),
		entry("J07BA02", "encephalitis, Japanese, inactivated, whole virus"),
		entry("J07BA03", "encephalitis, Japanese, live attenuated"),
		entry("J07BB", "Influenza vaccines"),
		entry("J07BB01", "influenza, inactivated, whole virus"),
		entry("J07BB02", "influenza, inactivated, split virus or surface antigen"),
		entry("J07BB03", "influenza, live attenuated"),
		entry("J07BB04", "influenza, virus like particles"),
		entry("J07BB05", "influenza, RNA-based vaccine"),
		entry("J07BC", "Hepatitis vaccines"),
		entry("J07BC01", "hepatitis B, purified antigen"),
		entry("J07BC02", "hepatitis A, inactivated, whole virus"),
		entry("J07BC20", "combinations"),
		entry("J07BD", "Measles vaccines"),
		entry("J07BD01", "measles, live attenuated"),
		entry("J07BD51", "measles, combinations with mumps, live attenuated"),
		entry("J07BD52", "measles, combinations with mumps and rubella, live attenuated"),
		entry("J07BD53", "measles, combinations with rubella, live attenuated"),
		entry("J07BD54", "measles, combinations with mumps, rubella and varicella, live attenuated"),
		entry("J07BE", "Mumps vaccines"),
		entry("J07BE01", "mumps, live attenuated"),
		entry("J07BF", "Poliomyelitis vaccines"),
		entry("J07BF01", "poliomyelitis oral, monovalent, live attenuated"),
		entry("J07BF02", "poliomyelitis oral, trivalent, live attenuated"),
		entry("J07BF03", "poliomyelitis, trivalent, inactivated, whole virus"),
		entry("J07BF04", "poliomyelitis oral, bivalent, live attenuated"),
		entry("J07BG", "Rabies vaccines"),
		entry("J07BG01", "rabies, inactivated, whole virus"),
		entry("J07BH", "Rota virus diarrhea vaccines"),
		entry("J07BH01", "rota virus, live attenuated"),
		entry("J07BH02", "rota virus, pentavalent, live, reassorted"),
		entry("J07BJ", "Rubella vaccines"),
		entry("J07BJ01", "rubella, live attenuated"),
		entry("J07BJ51", "rubella, combinations with mumps, live attenuated"),
		entry("J07BK", "Varicella zoster vaccines"),
		entry("J07BK01", "varicella, live attenuated"),
		entry("J07BK02", "zoster, live attenuated"),
		entry("J07BK03", "zoster, purified antigen"),
		entry("J07BL", "Yellow fever vaccines"),
		entry("J07BL01", "yellow fever, live attenuated"),
		entry("J07BM", "Papillomavirus vaccines"),
		entry("J07BM01", "papillomavirus (human types 6, 11, 16, 18)"),
		entry("J07BM02", "papillomavirus (human types 16, 18)"),
		entry("J07BM03", "papillomavirus (human types 6, 11, 16, 18, 31, 33, 45, 52, 58)"),
		entry("J07BN", "Covid-19 vaccines", "Vaccino per Covid-19"),
		entry("J07BN01", "covid-19, RNA-based vaccine"),
		entry("J07BN02", "covid-19, viral vector, non-replicating"),
		entry("J07BN03", "covid-19, inactivated virus"),
		entry("J07BN04", "covid-19, protein subunit"),
		entry("J07BN05", "covid-19, virus-like particles"),
		entry("J07BX", "Other viral vaccines"),
		entry("J07BX01", "smallpox and monkeypox vaccines", "smallpox vaccines"),
		entry("J07BX02", "ebola vaccines"),
		entry("J07BX04", "dengue virus vaccines"),
		entry("J07BX05", "respiratory syncytial virus vaccines"),
		entry("J07BX06", "enterovirus 71 vaccines"),
		entry("J07CA", "Bacterial and viral vaccines, combined"),
		entry("J07CA01", "diphtheria-poliomyelitis-tetanus"),
		entry("J07CA02", "diphtheria-pertussis-poliomyelitis-tetanus"),
		entry("J07CA03", "diphtheria-rubella-tetanus"),
		entry("J07CA04", "haemophilus influenzae B and poliomyelitis"),
		entry("J07CA05", "diphtheria-hepatitis B-pertussis-tetanus"),
		entry("J07CA06", "diphtheria-haemophilus influenzae B-pertussis-poliomyelitis-tetanus"),
		entry("J07CA07", "diphtheria-hepatitis B-tetanus"),
		entry("J07CA08", "haemophilus influenzae B and hepatitis B"),
		entry("J07CA09", "diphtheria-haemophilus influenzae B-pertussis-poliomyelitis-tetanus-hepatitis B"),
		entry("J07CA10", "typhoid-hepatitis A"),
		entry("J07CA11", "diphtheria-haemophilus influenzae B-pertussis-tetanus-hepatitis B"),
		entry("J07CA12", "diphtheria-pertussis-poliomyelitis-tetanus-hepatitis B"),
		entry("J07CA13", "diphtheria-haemophilus influenzae B-pertussis-tetanus-hepatitis B-meningococcus A + C"),
		entry("J07XA", "Parasitic vaccines"),
		entry("J07XA01", "malaria vaccines"),
		entry("LP199190-2", "Patologia"),
		entry("LP267463-0", "Reddito"),
		entry("LP417541-2", "Tampone molecolare per Covid-19"),
		entry("LP418019-8", "Tampone antigenico per Covid-19"),
		entry("P00", "De-Oscuramento in alimentazione"),
		entry("P81", "Versioni precedenti Profilo Sanitario Sintetico"),
		entry("P97", "Oscuramento al genitore"),
		entry("P98", "Oscuramento all’assistito"),
		entry("P99", "Oscuramento del documento"),
		entry("PUBLICPOL", "Prescrizione farmaceutica SSN"),
		entry("pay", "Prescrizione farmaceutica non a carico SSN")
	);

	/** Descrizioni ammesse per codice (23 codici). */
	public static final Map<String, Set<String>> FORMAT_CODE = Map.ofEntries(
		entry("2.16.840.1.113883.2.9.10.1.1", "Referto di Laboratorio"),
		entry("2.16.840.1.113883.2.9.10.1.11.1.1", "Scheda della singola Vaccinazione"),
		entry("2.16.840.1.113883.2.9.10.1.11.1.2", "Certificato Vaccinale"),
		entry("2.16.840.1.113883.2.9.10.1.12.1", "Documento generico"),
		entry("2.16.840.1.113883.2.9.10.1.13.1.1", "Erogato SistemaTS farmaceutica"),
		entry("2.16.840.1.113883.2.9.10.1.13.1.2", "Erogato SistemaTS specialistica"),
		entry("2.16.840.1.113883.2.9.10.1.2", "Prescrizione"),
		entry("2.16.840.1.113883.2.9.10.1.2.1", "Prescrizione farmaceutica Sistema TS"),
		entry("2.16.840.1.113883.2.9.10.1.2.2", "Prescrizione specialistica Sistema TS"),
		entry("2.16.840.1.113883.2.9.10.1.4.1.1", "Profilo Sanitario Sintetico"),
		entry("2.16.840.1.113883.2.9.10.1.5", "Lettera di Dimissione Ospedaliera"),
		entry("2.16.840.1.113883.2.9.10.1.6.1", "Verbale di Pronto Soccorso"),
		entry("2.16.840.1.113883.2.9.10.1.7.1", "Referto di Radiologia"),
		entry("2.16.840.1.113883.2.9.10.1.8.1", "Referto di Anatomia Patologica"),
		entry("2.16.840.1.113883.2.9.10.1.9.1", "Referto di Specialistica Ambulatoriale"),
		entry("2.16.840.1.113883.2.9.4.3.14", "Piano Terapeutico"),
		entry("FHIRDocumentTaccuino", "Documento on-demand contenente i dati di Taccuino"),
		entry("PDF", "PDF"),
		entry("ScanDocument", "Scansione Documento Cartaceo"),
		entry("SistemaTS-Esenzione", "Esenzione da reddito Sistema TS"),
		entry("SistemaTS-Prescrizione", "Prescrizione Sistema TS"),
		entry("SistemaTS-Prestazione", "Erogato Sistema TS"),
		entry("TXT", "TXT")
	);

	/** Descrizioni ammesse per codice (6 codici). */
	public static final Map<String, Set<String>> HEALTHCARE_FACILITY_CODE = Map.ofEntries(
		entry("Cittadino", "Cittadino"),
		entry("MdsPN-DGC", "MdsPN-DGC"),
		entry("Ospedale", "Ospedale"),
		entry("Prevenzione", "Prevenzione"),
		entry("SistemaTS", "SistemaTS"),
		entry("Territorio", "Territorio")
	);

	/** Descrizioni ammesse per codice (93 codici). */
	public static final Map<String, Set<String>> PRACTICE_SETTING_CODE = Map.ofEntries(
		entry("AD_PSC001", "Allergologia"),
		entry("AD_PSC002", "Day Hospital"),
		entry("AD_PSC003", "Anatomia e Istologia Patologica"),
		entry("AD_PSC004", "Osservazione breve intensiva (OBI)", "Osservazione breve intensiva (OBI) e Pronto Soccorso"),
		entry("AD_PSC005", "Angiologia"),
		entry("AD_PSC006", "Cardiochirurgia Pediatrica"),
		entry("AD_PSC007", "Cardiochirurgia"),
		entry("AD_PSC008", "Cardiologia"),
		entry("AD_PSC009", "Chirurgia Generale"),
		entry("AD_PSC010", "Chirurgia Maxillo-Facciale", "Chirurgia Maxillo-facciale"),
		entry("AD_PSC011", "Chirurgia Pediatrica"),
		entry("AD_PSC012", "Chirurgia Plastica"),
		entry("AD_PSC013", "Chirurgia Toracica"),
		entry("AD_PSC014", "Chirurgia Vascolare"),
		entry("AD_PSC015", "Medicina Sportiva"),
		entry("AD_PSC018", "Ematologia e Immunoematologia"),
		entry("AD_PSC019", "Malattie Endocrine, del Ricambio e della Nutrizione"),
		entry("AD_PSC020", "Immunologia"),
		entry("AD_PSC021", "Geriatria"),
		entry("AD_PSC024", "Malattie Infettive e Tropicali"),
		entry("AD_PSC025", "Medicina del Lavoro"),
		entry("AD_PSC026", "Medicina Generale"),
		entry("AD_PSC027", "Medicina Legale"),
		entry("AD_PSC028", "Unita Spinale"),
		entry("AD_PSC029", "Nefrologia"),
		entry("AD_PSC030", "Neurochirurgia"),
		entry("AD_PSC031", "Nido"),
		entry("AD_PSC032", "Neurologia"),
		entry("AD_PSC033", "Neuropsichiatria Infantile"),
		entry("AD_PSC034", "Oculistica"),
		entry("AD_PSC035", "Odontoiatria e Stomatologia"),
		entry("AD_PSC036", "Ortopedia e Traumatologia"),
		entry("AD_PSC037", "Ostetricia e Ginecologia"),
		entry("AD_PSC038", "Otorinolaringoiatria"),
		entry("AD_PSC039", "Pediatria"),
		entry("AD_PSC040", "Psichiatria"),
		entry("AD_PSC041", "Medicina termale"),
		entry("AD_PSC042", "Tossicologia"),
		entry("AD_PSC043", "Urologia"),
		entry("AD_PSC046", "Grandi Ustioni Pediatriche"),
		entry("AD_PSC047", "Grandi Ustionati"),
		entry("AD_PSC048", "Nefrologia (Abilitazione Trapianto Rene)"),
		entry("AD_PSC049", "Terapia Intensiva"),
		entry("AD_PSC050", "Unità Coronarica"),
		entry("AD_PSC051", "Astanteria", "Dermatologia"),
		entry("AD_PSC052", "Dermatologia"),
		entry("AD_PSC054", "Emodialisi"),
		entry("AD_PSC055", "Farmacologia Clinica"),
		entry("AD_PSC056", "Recupero e Riabilitazione Funzionale"),
		entry("AD_PSC057", "Fisiopatologia della Riabilitazione Umana"),
		entry("AD_PSC058", "Gastroenterologia"),
		entry("AD_PSC060", "Lungodegenti"),
		entry("AD_PSC061", "Medicina Nucleare"),
		entry("AD_PSC062", "Neonatologia"),
		entry("AD_PSC064", "Oncologia"),
		entry("AD_PSC065", "Oncoematologia Pediatrica"),
		entry("AD_PSC066", "Oncoematologia"),
		entry("AD_PSC067", "Pensionanti", "Pensionato"),
		entry("AD_PSC068", "Pneumologia, Fisiopatologia Respiratoria, Tisiologia"),
		entry("AD_PSC069", "Radiologia"),
		entry("AD_PSC070", "Radioterapia"),
		entry("AD_PSC071", "Reumatologia"),
		entry("AD_PSC072", "Terapia Intensiva pediatrica"),
		entry("AD_PSC073", "Terapia Intensiva Neonatale"),
		entry("AD_PSC074", "Radioterapia Oncologica"),
		entry("AD_PSC075", "Neuro-Riabilitazione"),
		entry("AD_PSC076", "Neurochirurgia Pediatrica"),
		entry("AD_PSC077", "Nefrologia Pediatrica"),
		entry("AD_PSC078", "Anestesia e Rianimazione", "Urologia Pediatrica"),
		entry("AD_PSC082", "Anestesia e Rianimazione"),
		entry("AD_PSC094", "Terapia Intensiva", "Terapia semi-intensiva"),
		entry("AD_PSC096", "Terapia del dolore"),
		entry("AD_PSC097", "Detenuti"),
		entry("AD_PSC098", "Day Surgery", "Day Surgery Plurispecialistica"),
		entry("AD_PSC099", "Cure palliative", "Hospice"),
		entry("AD_PSC100", "Laboratorio Analisi Chimico Cliniche"),
		entry("AD_PSC101", "Microbiologia e Virologia"),
		entry("AD_PSC102", "Centro Trasfusionale e Immunoematologico"),
		entry("AD_PSC103", "Radiodiagnostica"),
		entry("AD_PSC104", "Neuroradiologia"),
		entry("AD_PSC106", "Pronto Soccorso e OBI"),
		entry("AD_PSC107", "Poliambulatorio"),
		entry("AD_PSC109", "Centrale Operativa 118"),
		entry("AD_PSC120", "Trapianto Organi e Tessuti"),
		entry("AD_PSC121", "Comparti Operatori - Degenza Ordinaria"),
		entry("AD_PSC122", "Comparti Operatori - Day Surgery"),
		entry("AD_PSC126", "Libera Professione Degenza"),
		entry("AD_PSC127", "Hospice Ospedaliero", "Hospice Ospidaliero"),
		entry("AD_PSC129", "Trapianto Organi e Tessuti"),
		entry("AD_PSC130", "Medicina di Base"),
		entry("AD_PSC131", "Assistenza Territoriale"),
		entry("AD_PSC199", "Raccolta Consenso"),
		entry("AD_PSC999", "Altro", "Astrologia")
	);

	/**
	 * Display name ammessi per il typeCode: il Display Name LOINC in inglese della Tabella 2.19-1 dell'affinity domain
	 * e le descrizioni in italiano usate dal gateway (enum dei tipi documento) e raccomandate dagli schematron dei CDA
	 * (es. "Nota di consulto"). Il confronto ignora maiuscole e minuscole (vedi {@link #isValidIgnoreCase}).
	 */
	public static final Map<String, Set<String>> TYPE_CODE = Map.ofEntries(
		entry("57833-6", "Prescription for medication", "Prescrizione farmaceutica"),
		entry("60591-5", "Patient summary Document", "Profilo Sanitario Sintetico"),
		entry("11502-2", "Laboratory report", "Referto di Laboratorio"),
		entry("57829-4", "Prescription for medical equipment or product", "Prescrizione per prodotto o apparecchiature mediche"),
		entry("34105-7", "Hospital Discharge summary", "Lettera di dimissione ospedaliera"),
		entry("18842-5", "Discharge summary", "Lettera di dimissione non ospedaliera"),
		entry("59258-4", "Emergency department Discharge summary", "Verbale di pronto soccorso"),
		entry("68604-8", "Radiology Diagnostic study note", "Referto di radiologia", "Referto radiologico"),
		entry("11526-1", "Pathology study", "Referto di anatomia patologica"),
		entry("59284-0", "Consent Document", "Documento dei consensi"),
		entry("104531-9", "Temporary incapacity certificate", "Certificato di malattia"),
		entry("57832-8", "Prescription for diagnostic or specialist care", "Prescrizione diagnostica o specialistica"),
		entry("60593-1", "Medication dispensed.extended Document", "Erogazione farmaceutica"),
		entry("11488-4", "Consult note", "Referto specialistico", "Nota di consulto"),
		entry("57827-8", "Reason for co-payment exemption", "Documento di esenzione"),
		entry("81223-0", "Referral note - recommended C-CDA R2.0 and R2.1 sections", "Erogazione specialistica"),
		entry("18776-5", "Plan of care note", "Piano terapeutico"),
		entry("97500-3", "Proof of COVID-19 immunization or negative status certificate", "Certificazione verde Covid-19 (Digital Green Certificate)"),
		entry("87273-9", "Immunization note", "Scheda di singola vaccinazione", "Scheda singola vaccinazione"),
		entry("82593-5", "Immunization summary report", "Certificato vaccinale"),
		entry("97499-8", "Proof of COVID-19 recovery certificate", "Certificato di guarigione da Covid-19"),
		entry("55750-4", "Patient safety report", "Resoconto relativo alla sicurezza del paziente"),
		entry("68814-3", "Pediatrics Evaluation note", "Bilanci di salute pediatrici"),
		entry("103140-0", "Personal health attachment Document", "Personal health attachment (documento generico inserito dal paziente in caso di taccuino)"),
		entry("102033-8", "Personnel Pathology network list", "Pathology network list (documento proveniente da reti di patologie)"),
		entry("103144-2", "Medical equipment dispensed.brief Document", "Medical equipment dispensed.brief"),
		entry("103145-9", "Medical equipment dispensed.extended Document", "Medical equipment dispensed.extended"),
		entry("103146-7", "Specialist care dispensed.brief Document", "Specialist care dispensed.brief"),
		entry("103147-5", "Specialist care dispensed.extended Document", "Specialist care dispensed.extended"),
		entry("101136-0", "Radiation oncology End of treatment letter", "Lettera di fine trattamento"),
		entry("101134-5", "Appointment reminder", "Promemoria di appuntamento"),
		entry("101133-7", "Organ AndOr tissue donation consent Document", "Consenso alla donazione di organo e/o tessuto"),
		entry("100971-1", "Clinical record panel", "Cartella clinica"),
		entry("53576-5", "Personal Health Monitoring Report", "Documento contenente dati Taccuino, Bundle di tipo collection"),
		entry("101881-1", "Implant card", "Tessera portatori di impianto"),
		entry("108276-7", "Screening invitation letter", "Lettera di invito per screening o altri percorsi di prevenzione"),
		entry("111490-9", "Immunization Invitation Letter", "Lettera di invito per vaccinazione"),
		entry("112062-5", "Telehealth Personal Health Monitoring Report", "Relazione di Telemonitoraggio"),
		entry("75496-0", "Telehealth Note", "Referto di Televisita"),
		entry("85208-7", "Telehealth Consult note", "Referto di Teleconsulto"),
		entry("112063-3", "Telehealth Teleassistance Report", "Referto di Teleassistenza"),
		entry("111827-2", "Telehealth Periodic Personal Health Monitoring Report", "Report settimanale di telemonitoraggio"),
		entry("29304-3", "Erogazione farmaceutica"),
		entry("28653-4", "Certificato di malattia")
	);

	/** Descrizioni ammesse per codice (9 codici). */
	public static final Map<String, Set<String>> CONTENT_TYPE_CODE = Map.ofEntries(
		entry("CON", "Consulto"),
		entry("DIS", "Discharge"),
		entry("ERP", "Erogazione Prestazione Prenotata"),
		entry("INI", "Documenti INI"),
		entry("OBS", "Documento stato di salute"),
		entry("PHR", "Personal Health Record Update"),
		entry("PN-DGC", "Documenti PN-DGC"),
		entry("Sistema TS", "Documenti sistema TS"),
		entry("SistemaTS", "Documenti sistema TS")
	);

	/**
	 * {@code true} se ogni Classification ha il display name ({@code Name/LocalizedString/@value}) valorizzato e,
	 * quando il codice ({@code nodeRepresentation}) è noto, uguale a una delle descrizioni ammesse per quel codice.
	 * Un codice non ammesso è compito della regola sul valore del codice (R30, R35, …).
	 */
	public static boolean isValid(NodeList classifications, Map<String, Set<String>> allowed) {
		for (int i = 0; classifications != null && i < classifications.getLength(); i++) {
			Element classification = (Element) classifications.item(i);
			String displayName = displayName(classification);
			if (!ShieldChecks.present(displayName)) {
				return false;
			}
			Set<String> descriptions = allowed.get(classification.getAttribute("nodeRepresentation").trim());
			if (descriptions != null && !descriptions.contains(displayName.trim())) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Come {@link #isValid(NodeList, Map)}, ma il display name viene confrontato con le descrizioni ammesse ignorando
	 * maiuscole e minuscole (es. "Nota di consulto", "NOTA DI CONSULTO").
	 */
	public static boolean isValidIgnoreCase(NodeList classifications, Map<String, Set<String>> allowed) {
		for (int i = 0; classifications != null && i < classifications.getLength(); i++) {
			Element classification = (Element) classifications.item(i);
			String displayName = displayName(classification);
			if (!ShieldChecks.present(displayName)) {
				return false;
			}
			Set<String> descriptions = allowed.get(classification.getAttribute("nodeRepresentation").trim());
			if (descriptions != null && descriptions.stream().noneMatch(d -> d.equalsIgnoreCase(displayName.trim()))) {
				return false;
			}
		}
		return true;
	}

	private static String displayName(Element classification) {
		for (Node name = classification.getFirstChild(); name != null; name = name.getNextSibling()) {
			if (name instanceof Element nameElement && "Name".equals(nameElement.getLocalName())) {
				NodeList strings = nameElement.getElementsByTagNameNS("*", "LocalizedString");
				return strings.getLength() == 0 ? null : ((Element) strings.item(0)).getAttribute("value");
			}
		}
		return null;
	}

	private static Map.Entry<String, Set<String>> entry(String code, String... descriptions) {
		return Map.entry(code, Set.of(descriptions));
	}
}
