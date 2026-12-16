package it.finanze.sanita.fse2.ms.iniclient.client.impl.shield;

import static it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldOperationEnum.DELETE;
import static it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldOperationEnum.QUERY;
import static it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldOperationEnum.REGISTER;
import static it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.ShieldOperationEnum.UPDATE;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.AbstractShieldAssertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PFA15Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PFA8Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT14Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT17Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT19Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT1Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT22Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT25Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT27Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT29Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT30Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT32Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT36Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT38Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT3Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT4Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT7Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R102Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R105Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R108Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R10Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R111Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R114Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R14Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R163Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R166Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R167Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R170Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R175Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R185Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R186Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R187Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R189Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R191Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R192Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R193Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R194Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R195Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R196Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R197Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R200Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R204Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R205Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R206Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R210Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R23Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R26Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R29Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R31Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R34Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R36Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R39Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R41Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R44Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R46Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R49Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R51Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R54Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R56Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R59Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R69Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R72Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R76Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R79Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R86Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R8Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R90Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R92Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R95Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R99Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.AbstractShieldPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFA15Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFA8DocumentEntryPatientIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFA8ResourceIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFA8SourcePatientIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFA8SubmissionSetPatientIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT14EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT14Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT14NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT17EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT17Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT19EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT19Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT1IssuerPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT22EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT22Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT25EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT25Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT27EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT27Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT30EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT29Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT29WrongOidPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT29WrongLengthPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT30Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT32EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT32Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT36EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT36Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT38EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT38Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT3ConsentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT4NameIDPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT4SubjectPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT7Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R102Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R105Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R108Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R10Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R111Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R114Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R14Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R14NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R163Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R166Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R166OidPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R166TypePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R166AccessionPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R167Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R170Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R175Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R185Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R185MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R185NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R186Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R187Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R187MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R187NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R189Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R189MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R189NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R191Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R191MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R191NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R192Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R193Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R193MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R193NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R194Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R195Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R195MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R195NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R196Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R197Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R200Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R200SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R204Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R204MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R204NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R205Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R206Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R210Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R210NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R210SecondClassificationPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R23Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R26Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R29Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R31Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R34Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R36Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R39Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R39SecondClassificationPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R41Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R44Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R46Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R49Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R51Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R54Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R56Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R59Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R69Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R72Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R76Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R79Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R86Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R8Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R90Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R92Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R95Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R99Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PFA7Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PFC1Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PFC3Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PFC4Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PFC5Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PFC6Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT10Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT11Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT12Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT13Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT15Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT16Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT18Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT20Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT23Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT24Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT26Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT28Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT31Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT33Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT34Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT35Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT37Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT51Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT52Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT61Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT5Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT6Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT8Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PME1Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PST4Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R103Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R104Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R109Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R110Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R115Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R116Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R117Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R118Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R119Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R146Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R11Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R12Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R148Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R150Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R153Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R158Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R159Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R15Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R160Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R161Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R162Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R164Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R168Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R169Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R16Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R171Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R174Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R176Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R177Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R17Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R18Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R190Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R198Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R199Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R19Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R201Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R203Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R20Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R211Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R212Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R213Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R214Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R217Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R218Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R219Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R226Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R227Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R228Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R229Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R22Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R230Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R231Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R232Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R233Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R25Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R28Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R30Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R32Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R35Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R38Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R3Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R40Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R43Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R45Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R48Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R50Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R53Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R55Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R58Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R5Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R6Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R60Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R61Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R62Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R63Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R66Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R67Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R68Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R73Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R74Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R75Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R80Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R81Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R83Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R84Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R87Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R89Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R91Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R94Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R96Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R97Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R98Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFA7Poison1;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFA7Poison2;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFA7Poison3;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFC1Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFC1SignatureValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFC1DigestValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFC3Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFC4Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFC5Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PFC6Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT12Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT13EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT13Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT15Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT16EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT16Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT18Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT20Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT21Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT21SchemePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT21ParenthesesPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT21SeparatorPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT21CodePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT21EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT21NotAllowedPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT23Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT24EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT24Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT26Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT28Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT31Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT33EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT33Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT34Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT35EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT35Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT37Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT51Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT52Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT61Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT61LaboratoryPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT52EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT5Poison1;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT5Poison2;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT6Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT8Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PME1Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PST4Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R103Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R104Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R109Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R109LeadingZeroPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R109OrganizationPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R109BranchPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R109SuffixPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R110Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R115Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R116Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R117Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R117NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R118Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R118NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R119Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R119NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R146Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R146EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R146MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R11Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R12Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R148Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R150Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R153Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R158Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R159Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R159SpacePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R15Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R160Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R161Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R161NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R161MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R162Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R164Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R168Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R16Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R171Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R174Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R174SubmissionSetNoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R176Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R177Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R177NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R177SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R17Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R17RoleMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R17InstitutionMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R17PersonMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R18Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R190Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R198Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R199Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R19Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R201Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R203Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R20Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R211Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R212Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R213Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R214Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R217Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R218Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R219Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R219RoleMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R219InstitutionMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R219PersonMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R226Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R226SpecialisticaPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R226NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R227Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R227NoEventCodePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R227DeOscuramentoPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R228Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R229Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R22Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R230Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R230NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R231Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R232Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R232MismatchPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R232CodeOnlyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R233Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R233EmptyComponentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R233ExtraComponentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R25Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R25PersonOidPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R25PersonCfPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R25RolePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R25InstitutionPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R28Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R30Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R32Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R35Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R38Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R3Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R40Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R43Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R45Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R45NotAllowedPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R48Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R50Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R53Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R55Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R58Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R5Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R6Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R6EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R60Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R63Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R66Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R67Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R68Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R73Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R74Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R75Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R80Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R80RegionPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R80LeadingZeroPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R80BranchPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R80OidPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R80SistemaTsPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R80ExtensionPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R81Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R83Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R83NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R84Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R84NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R87Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R89Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R91Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R94Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R96Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R98Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R64Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R64Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R65Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R65Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R65NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT2Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R179Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R180Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R182Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R179Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R179LowerCasePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R179SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R180Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R180NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R180SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R182Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R182NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R182SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R173OidNotAllowedPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R175NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R175SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R175SubmissionSetNoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R20EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R20NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R169FormatPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R169EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R163EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R167NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R190EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R15EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R15NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R12EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R149Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R149Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R149EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R148MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R148NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R87EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R87NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R76EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R69EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R56WrongValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R8EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R23EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R29EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R34EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R39EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R44EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R49EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R54EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R59EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R72EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R79EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R86EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R90EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R95EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R102EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R108EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R114EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R10EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R3EmptyListPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT15MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT18MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT20MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT23MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT26MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT28MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT31MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT34MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT37MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT12MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11RolePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11SubjectIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11PurposeOfUsePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11OrganizationIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11OrganizationPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11ResourceIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11ActionIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11Hl7TypePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11LocalityPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11ConsentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11SubjectApplicationIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11SubjectApplicationVendorPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11SubjectApplicationVersionPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT11SubjectAuthenticatorPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10RolePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10SubjectIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10PurposeOfUsePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10OrganizationIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10OrganizationPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10ResourceIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10ActionIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10Hl7TypePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10LocalityPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10ConsentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10SubjectApplicationVendorPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10SubjectApplicationVersionPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT10SubjectAuthenticatorPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R21Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R21Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R21DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R27Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R27Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R27DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R33Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R33Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R33DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R37Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R37Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R37DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R42Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R42Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R42DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R47Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R47Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R47DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R52Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R52Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R52DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R57Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R57Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R57DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R70Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R70Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R70DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R77Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R77Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R77DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R88Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R88Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R88DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R93Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R93Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R93DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R100Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R100Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R100DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R106Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R106Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R106DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R112Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R112Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R112DifferentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT51HeaderMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT51HeaderEmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT51BodyMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT51BodyEmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.D1Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.D1Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.D2Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.D2Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.D4Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.D4Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.D5Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.D5Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.D5EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.D5SecondRefPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.D6Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.D6Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.D6OidPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.D6SecondRefPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R173Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R168AfterStopPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R173NamePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R173OidPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R173OidEmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R173IdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R173SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R173SubmissionSetEmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R154Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R156Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R154Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R154TargetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R154TargetMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R156Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R156NoLocalizedStringPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R115PrefixPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R115BranchPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R115InstancePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R115NonNumericPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R98OutsideSubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R98ExtrinsicObjectPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R91PersonOidPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R91PersonCfPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R91RolePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R91InstitutionPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R22EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R22MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R28EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R28MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R32EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R32MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R38EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R38MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R43EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R43MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R48EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R48MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R53EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R53MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R58EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R58MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R89EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R89MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R94EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R94MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R82Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R82Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R82EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R82SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R82WrongSchemePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q1Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q1Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q2Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q2Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q2EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q3Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q3Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q4Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q4Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q4ParenthesisPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q5Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q5Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q6Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q6Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q7Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q7Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q8Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q8Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q9Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q9Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q10Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q10Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q12Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q12Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q12NotAllowedPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q13Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q13Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q15Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q15Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q18Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q18Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.Q19Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.Q19Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.QUS1Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.QUS1Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.QMP1QueryAssertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.QMP1Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.QMP2Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.QMP2Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.QMP2NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.QMP3Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.QMP3Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.QMP4Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.QMP4Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R85Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R85Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R85EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R75SourcePatientIdMissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R71Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R71Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R71EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R71MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R78Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R78Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R78EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R78MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R101Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R101Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R101EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R101MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R107Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R107Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R107EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R107MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R113Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R113Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R113EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R113MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R26WrongValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R31WrongValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R36WrongValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R41WrongValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R46WrongValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R51WrongValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R92WrongValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R164MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R174MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R198MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R211MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R212MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R213MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R214MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R217MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R30MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R35MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R50MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R55MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R60MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R61Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R61EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R61SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R62Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R62EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R62MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R96MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R97Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R97EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R97MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R164EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R168EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R174EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R198EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R211EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R212EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R213EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R214EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R217EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R30EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R35EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R50EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R55EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R60EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R73EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R96EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R13Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R13Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R13EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R13SubmissionSetPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R13ClassificationPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R13AssociationPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R4Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.R7Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R4Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R4MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R7Poison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R7DocumentEntryPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.R8MissingPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.assertions.PIT45Assertion;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT45AttributePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT45NoValuePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT45EmptyPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2RolePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2SubjectIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2PurposeOfUsePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2OrganizationIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2ResourceIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2ActionIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2Hl7TypePoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2LocalityPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2ConsentPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2SubjectApplicationIdPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2SubjectApplicationVendorPoison;
import it.finanze.sanita.fse2.ms.iniclient.client.impl.shield.poison.PIT2SubjectApplicationVersionPoison;
import lombok.Getter;

/**
 * Regole dello shield.
 * <p>
 * Ogni regola dichiara, come ultimo parametro, i tipi di richiesta ({@link ShieldOperationEnum}) su cui viene
 * valutata. Lo shield ricava il tipo di richiesta dalla {@code wsa:Action} del messaggio ed esegue solo le regole
 * che lo contengono. Per aggiungere una regola basta indicare qui le operazioni a cui si applica, es.
 * {@code REGISTER, UPDATE} per il body di registrazione o {@code REGISTER, UPDATE, QUERY, DELETE} per l'header SAML.
 * Una regola senza operazioni è disattivata: resta definita (con assertion e poison) ma non viene mai eseguita.
 */
@Getter
public enum XDSFaultEnum {

	PST4(
	    XDSFaultTypeEnum.SECURITY_TOKEN_UNAVAILABLE,
	    "Missing attribute assertion",
	    PST4Assertion.class,
	    List.of(
	    	PST4Poison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT1(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Missing Issuer in assertion",
	    PIT1Assertion.class,
	    List.of(
    		PIT1IssuerPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT2(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Missing mandatory attributes in the attribute assertion",
	    PIT2Assertion.class,
	    List.of(
	    	PIT2RolePoison.class,
	    	PIT2SubjectIdPoison.class,
	    	PIT2PurposeOfUsePoison.class,
	    	PIT2OrganizationIdPoison.class,
	    	PIT2ResourceIdPoison.class,
	    	PIT2ActionIdPoison.class,
	    	PIT2Hl7TypePoison.class,
	    	PIT2LocalityPoison.class,
	    	PIT2ConsentPoison.class,
	    	PIT2SubjectApplicationIdPoison.class,
	    	PIT2SubjectApplicationVendorPoison.class,
	    	PIT2SubjectApplicationVersionPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT3(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Patient consent cannot be false in case of purpose of use TREATMENT",
	    PIT3Assertion.class,
	    List.of(
    		PIT3ConsentPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT4(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Missing Subject or NameID in assertion",
	    PIT4Assertion.class,
	    List.of(
    		PIT4NameIDPoison.class,
    		PIT4SubjectPoison.class
    		),
	    REGISTER, UPDATE, QUERY, DELETE
		),
	PIT5(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Missing or invalid Conditions in assertion",
	    PIT5Assertion.class,
	    List.of(
	    	PIT5Poison1.class,
	    	PIT5Poison2.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT6(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Conditions.NotBefore greater than Conditions.NotOnOrAfter in assertion",
	    PIT6Assertion.class,
	    List.of(
	    	PIT6Poison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
    PIT7(
            XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
            "Missing AuthnStatement in assertion",
    	    PIT7Assertion.class,
    	    List.of(
    	    	PIT7Poison.class
    	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT8(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Multiple attribute statements",
	    PIT8Assertion.class,
	    List.of(
	    	PIT8Poison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT10(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Missing attribute Name in assertion",
	    PIT10Assertion.class,
	    List.of(
	    	PIT10Poison.class,
	    	PIT10RolePoison.class,
	    	PIT10SubjectIdPoison.class,
	    	PIT10PurposeOfUsePoison.class,
	    	PIT10OrganizationIdPoison.class,
	    	PIT10OrganizationPoison.class,
	    	PIT10ResourceIdPoison.class,
	    	PIT10ActionIdPoison.class,
	    	PIT10Hl7TypePoison.class,
	    	PIT10LocalityPoison.class,
	    	PIT10ConsentPoison.class,
	    	PIT10SubjectApplicationVendorPoison.class,
	    	PIT10SubjectApplicationVersionPoison.class,
	    	PIT10SubjectAuthenticatorPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT11(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong NameFormat for $ATTRIBUTE_NAME$",
	    PIT11Assertion.class,
	    List.of(
	    	PIT11Poison.class,
	    	PIT11RolePoison.class,
	    	PIT11SubjectIdPoison.class,
	    	PIT11PurposeOfUsePoison.class,
	    	PIT11OrganizationIdPoison.class,
	    	PIT11OrganizationPoison.class,
	    	PIT11ResourceIdPoison.class,
	    	PIT11ActionIdPoison.class,
	    	PIT11Hl7TypePoison.class,
	    	PIT11LocalityPoison.class,
	    	PIT11ConsentPoison.class,
	    	PIT11SubjectApplicationIdPoison.class,
	    	PIT11SubjectApplicationVendorPoison.class,
	    	PIT11SubjectApplicationVersionPoison.class,
	    	PIT11SubjectAuthenticatorPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT12(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $SUBJECTIDURN$ attribute value",
	    PIT12Assertion.class,
	    List.of(
	    	PIT12Poison.class,
	    	PIT12MissingPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT13(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong attribute value of $SUBJECTIDURN$",
	    PIT13Assertion.class,
	    List.of(
	    	PIT13Poison.class,
	    	PIT13EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT14(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $SUBJECTIDURN$ attribute values must be 1",
	    PIT14Assertion.class,
	    List.of(
	    	PIT14Poison.class,
	    	PIT14EmptyPoison.class,
	    	PIT14NoValuePoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT15(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $ACTIONIDURN$ attribute value",
	    PIT15Assertion.class,
	    List.of(
	    	PIT15Poison.class,
	    	PIT15MissingPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT16(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong attribute value of $ACTIONIDURN$",
	    PIT16Assertion.class,
	    List.of(
	    	PIT16Poison.class,
	    	PIT16EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT17(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $ACTIONIDURN$ attribute values must be 1",
	    PIT17Assertion.class,
	    List.of(
	    	PIT17Poison.class,
	    	PIT17EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT18(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $LOCALITYURN$ attribute value",
	    PIT18Assertion.class,
	    List.of(
	    	PIT18Poison.class,
	    	PIT18MissingPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT19(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $LOCALITYURN$ attribute values must be 1",
	    PIT19Assertion.class,
	    List.of(
	    	PIT19Poison.class,
	    	PIT19EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT20(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $TYPEURN$ attribute value",
	    PIT20Assertion.class,
	    List.of(
	    	PIT20Poison.class,
	    	PIT20MissingPoison.class
	),
	    REGISTER, UPDATE),
	PIT21(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong attribute value of $TYPEURN$",
	    PIT21Assertion.class,
	    List.of(
	    	PIT21SchemePoison.class,
	    	PIT21ParenthesesPoison.class,
	    	PIT21SeparatorPoison.class,
	    	PIT21CodePoison.class,
	    	PIT21EmptyPoison.class,
	    	PIT21NotAllowedPoison.class
	),
	    REGISTER, UPDATE),
	PIT22(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $TYPEURN$ attribute values must be 1",
	    PIT22Assertion.class,
	    List.of(
	    	PIT22Poison.class,
	    	PIT22EmptyPoison.class
	),
	    REGISTER, UPDATE),
	PIT23(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $PURPOSEOFUSEURN$ attribute value",
	    PIT23Assertion.class,
	    List.of(
	    	PIT23Poison.class,
	    	PIT23MissingPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT24(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong attribute value of $PURPOSEOFUSEURN$",
	    PIT24Assertion.class,
	    List.of(
	    	PIT24Poison.class,
	    	PIT24EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT25(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $PURPOSEOFUSEURN$ attribute values must be 1",
	    PIT25Assertion.class,
	    List.of(
	    	PIT25Poison.class,
	    	PIT25EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT26(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $ORGANIZATIONURN$ attribute value",
	    PIT26Assertion.class,
	    List.of(
	    	PIT26Poison.class,
	    	PIT26MissingPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT27(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $ORGANIZATIONURN$ attribute values must be 1",
	    PIT27Assertion.class,
	    List.of(
	    	PIT27Poison.class,
	    	PIT27EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT28(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $RESOURCEIDURN$ attribute value",
	    PIT28Assertion.class,
	    List.of(
	    	PIT28Poison.class,
	    	PIT28MissingPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT29(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong attribute value or authority not known of $RESOURCEIDURN$",
	    PIT29Assertion.class,
	    List.of(
	    	PIT29Poison.class,
	    	PIT29WrongOidPoison.class,
	    	PIT29WrongLengthPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT30(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $RESOURCEIDURN$ attribute values must be 1",
	    PIT30Assertion.class,
	    List.of(
	    	PIT30Poison.class,
	    	PIT30EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT31(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $CONSENTURN$ attribute value",
	    PIT31Assertion.class,
	    List.of(
	    	PIT31Poison.class,
	    	PIT31MissingPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT32(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $CONSENTURN$ attribute values must be 1",
	    PIT32Assertion.class,
	    List.of(
	    	PIT32Poison.class,
	    	PIT32EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT33(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong attribute value of $CONSENTURN$",
	    PIT33Assertion.class,
	    List.of(
	    	PIT33Poison.class,
	    	PIT33EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT34(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $ROLEURN$ attribute value",
	    PIT34Assertion.class,
	    List.of(
	    	PIT34Poison.class,
	    	PIT34MissingPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT35(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong attribute value of $ROLEURN$",
	    PIT35Assertion.class,
	    List.of(
	    	PIT35Poison.class,
	    	PIT35EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT36(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $ROLEURN$ attribute values must be 1",
	    PIT36Assertion.class,
	    List.of(
	    	PIT36Poison.class,
	    	PIT36EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT37(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong type of $ORGANIZATIONIDURN$ attribute value",
	    PIT37Assertion.class,
	    List.of(
	    	PIT37Poison.class,
	    	PIT37MissingPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT38(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "The number of $ORGANIZATIONIDURN$ attribute values must be 1",
	    PIT38Assertion.class,
	    List.of(
	    	PIT38Poison.class,
	    	PIT38EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT45(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "No current patient id exists",
	    PIT45Assertion.class,
	    List.of(
	    	PIT45AttributePoison.class,
	    	PIT45NoValuePoison.class,
	    	PIT45EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT51(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Mismatch between type code in header and body message: $ERROR$",
	    PIT51Assertion.class,
	    List.of(
	    	PIT51Poison.class,
	    	PIT51HeaderMissingPoison.class,
	    	PIT51HeaderEmptyPoison.class,
	    	PIT51BodyMissingPoison.class,
	    	PIT51BodyEmptyPoison.class
	    ),
	    // confronta hl7:type dell'header con il typeCode del body di registrazione
	    REGISTER, UPDATE),
	PIT52(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Wrong attribute value of urn:oasis:names:tc:xacml:2.0:subject:role",
	    PIT52Assertion.class,
	    List.of(
	    	PIT52Poison.class,
	    	PIT52EmptyPoison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PIT61(
	    XDSFaultTypeEnum.INVALID_SECURITY_TOKEN,
	    "Invalid header type code value for Access in EmergencyPSS",
	    PIT61Assertion.class,
	    List.of(
	    	PIT61Poison.class,
	    	PIT61LaboratoryPoison.class
	)),
	PME1(
	    XDSFaultTypeEnum.MESSAGE_EXPIRED,
	    "Assertion expired",
	    PME1Assertion.class,
	    List.of(
	    	PME1Poison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PFA7(
	    XDSFaultTypeEnum.FAILED_AUTHENTICATION,
	    "Missing patient id in body message",
	    PFA7Assertion.class,
	    List.of(
	    	PFA7Poison1.class,
	    	PFA7Poison2.class,
	    	PFA7Poison3.class
	    ),
	    // sourcePatientId e patientId di DocumentEntry e SubmissionSet sono nel body di registrazione
	    REGISTER, UPDATE),
	PFA8(
	    XDSFaultTypeEnum.FAILED_AUTHENTICATION,
	    "Mismatch between patient id in header and body message: $ERROR$",
	    PFA8Assertion.class,
	    List.of(
            PFA8ResourceIdPoison.class,
            PFA8SourcePatientIdPoison.class,
            PFA8DocumentEntryPatientIdPoison.class,
            PFA8SubmissionSetPatientIdPoison.class
		),
	    // confronta resource-id con i patientId del body di registrazione
	    REGISTER, UPDATE
	),
    PFA15(
            XDSFaultTypeEnum.FAILED_AUTHENTICATION,
            "Missing RepositoryUniqueId element",
    	    PFA15Assertion.class,
    	    List.of(
    	    	PFA15Poison.class
    	    ),
    	    // repositoryUniqueId è uno slot del DocumentEntry nel body di registrazione
    	    REGISTER, UPDATE),
	PFC1(
	    XDSFaultTypeEnum.FAILED_CHECK,
	    "Signature of the assertion not valid: $ERROR$",
	    PFC1Assertion.class,
	    List.of(
	    	PFC1Poison.class,
	    	PFC1SignatureValuePoison.class,
	    	PFC1DigestValuePoison.class
	)),
	PFC3(
	    XDSFaultTypeEnum.FAILED_CHECK,
	    "Certificate within the SAML assertion not issued by a trusted CA: $ERROR$",
	    PFC3Assertion.class,
	    List.of(
	    	PFC3Poison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PFC4(
	    XDSFaultTypeEnum.FAILED_CHECK,
	    "Public key not found into the KeyInfo element: $ERROR$",
	    PFC4Assertion.class,
	    List.of(
	    	PFC4Poison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PFC5(
	    XDSFaultTypeEnum.FAILED_CHECK,
	    "Missing certificate",
	    PFC5Assertion.class,
	    List.of(
	    	PFC5Poison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	PFC6(
	    XDSFaultTypeEnum.FAILED_CHECK,
	    "Wrong format of the certificate: $ERROR$",
	    PFC6Assertion.class,
	    List.of(
	    	PFC6Poison.class
	),
	    REGISTER, UPDATE, QUERY, DELETE),
	Q1(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Missing body",
	    Q1Assertion.class,
	    List.of(
	    	Q1Poison.class
	),
	    QUERY),
	Q2(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Missing response option value",
	    Q2Assertion.class,
	    List.of(
	    	Q2Poison.class,
	    	Q2EmptyPoison.class
	),
	    QUERY),
	Q3(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Wrong response option value",
	    Q3Assertion.class,
	    List.of(
	    	Q3Poison.class
	),
	    QUERY),
	Q4(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Wrong format value for $SLOTNAME$",
	    Q4Assertion.class,
	    List.of(
	    	Q4Poison.class,
	    	Q4ParenthesisPoison.class
	),
	    QUERY),
	Q5(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Wrong value of $XDSDocumentEntryPatientId",
	    Q5Assertion.class,
	    List.of(
	    	Q5Poison.class
	)),
	Q6(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Wrong value of $XDSDocumentEntryStatus",
	    Q6Assertion.class,
	    List.of(
	    	Q6Poison.class
	)),
	Q7(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Wrong value of $XDSDocumentEntryCreationTimeFrom",
	    Q7Assertion.class,
	    List.of(
	    	Q7Poison.class
	)),
	Q8(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Wrong value of $XDSDocumentEntryCreationTimeTo",
	    Q8Assertion.class,
	    List.of(
	    	Q8Poison.class
	)),
	Q9(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "$XDSDocumentEntryCreationTimeFrom greater than $XDSDocumentEntryCreationTimeTo",
	    Q9Assertion.class,
	    List.of(
	    	Q9Poison.class
	)),
	Q10(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Missing slot list",
	    Q10Assertion.class,
	    List.of(
	    	Q10Poison.class
	),
	    QUERY),
	Q12(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Wrong value format of $XDSDocumentEntryTypeCode",
	    Q12Assertion.class,
	    List.of(
	    	Q12Poison.class,
	    	Q12NotAllowedPoison.class
	)),
	Q13(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Either $XDSDocumentEntryEntryUUID or $XDSDocumentEntryUniqueId parameters must be present",
	    Q13Assertion.class,
	    List.of(
	    	Q13Poison.class
	),
	    QUERY),
	Q15(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Wrong $homeCommunityId value",
	    Q15Assertion.class,
	    List.of(
	    	Q15Poison.class
	),
	    QUERY),
	Q18(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Mismatch between $XDSDocumentEntryTypeCode and type in assertion",
	    Q18Assertion.class,
	    List.of(
	    	Q18Poison.class
	)),
	Q19(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_QUERY,
	    "Mismatch between URN UUID of ObjectRef and URN UUID of classification schemes or identification schemes",
	    Q19Assertion.class,
	    List.of(
	    	Q19Poison.class
	)),
	QUS1(
	    XDSFaultTypeEnum.XDS_UNKNOWN_STORED_QUERY,
	    "Do not understand stored query id",
	    QUS1Assertion.class,
	    List.of(
	    	QUS1Poison.class
	),
	    QUERY),
	QMP1(
	    XDSFaultTypeEnum.XDS_STORED_QUERY_MISSING_PARAM,
	    "Missing ad-hoc query",
	    QMP1QueryAssertion.class,
	    List.of(
	    	QMP1Poison.class
	),
	    QUERY),
	QMP2(
	    XDSFaultTypeEnum.XDS_STORED_QUERY_MISSING_PARAM,
	    "Missing value for slot $SLOT_NAME$",
	    QMP2Assertion.class,
	    List.of(
	    	QMP2Poison.class,
	    	QMP2NoValuePoison.class
	),
	    QUERY),
	QMP3(
	    XDSFaultTypeEnum.XDS_STORED_QUERY_MISSING_PARAM,
	    "Missing $XDSDocumentEntryPatientId",
	    QMP3Assertion.class,
	    List.of(
	    	QMP3Poison.class
	)),
	QMP4(
	    XDSFaultTypeEnum.XDS_STORED_QUERY_MISSING_PARAM,
	    "Missing $XDSDocumentEntryStatus",
	    QMP4Assertion.class,
	    List.of(
	    	QMP4Poison.class
	)),
	R3(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing metadata",
	    R3Assertion.class,
	    List.of(
	    	R3Poison.class,
	    	R3EmptyListPoison.class
	),
	    REGISTER, UPDATE),
	R4(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Do not understand the classification of the RegistryPackage",
	    R4Assertion.class,
	    List.of(
	    	R4Poison.class,
	    	R4MissingPoison.class
	),
	    REGISTER, UPDATE),
	R5(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing classified object for the classification of the RegistryPackage",
	    R5Assertion.class,
	    List.of(
	    	R5Poison.class
	),
	    REGISTER, UPDATE),
	R6(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong classification scheme value of the classification related to the association: $association_ID$",
	    R6Assertion.class,
	    List.of(
	    	R6Poison.class,
	    	R6EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R7(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong classified object value of the classification related to the association: $association_ID$",
	    R7Assertion.class,
	    List.of(
	    	R7Poison.class,
	    	R7DocumentEntryPoison.class
	),
	    REGISTER, UPDATE),
	R8(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type value of the classification related to the association: $association_ID$",
	    R8Assertion.class,
	    List.of(
	    	R8Poison.class,
	    	R8MissingPoison.class,
	    	R8EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R10(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of extrinsic object",
	    R10Assertion.class,
	    List.of(
	    	R10Poison.class,
	    	R10EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R11(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.entryUUID",
	    R11Assertion.class,
	    List.of(
	    	R11Poison.class
	),
	    REGISTER, UPDATE),
	R12(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.mimeType",
	    R12Assertion.class,
	    List.of(
	    	R12Poison.class,
	    	R12EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R13(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing slot name",
	    R13Assertion.class,
	    List.of(
	    	R13Poison.class,
	    	R13EmptyPoison.class,
	    	R13SubmissionSetPoison.class,
	    	R13ClassificationPoison.class,
	    	R13AssociationPoison.class
	),
	    REGISTER, UPDATE),
    R14(
            XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
            "Missing value for slot $SLOT_NAME$",
    	    R14Assertion.class,
    	    List.of(
    	    	R14Poison.class,
    	    	R14NoValuePoison.class
    	),
	    REGISTER, UPDATE),
	R15(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.creationTime",
	    R15Assertion.class,
	    List.of(
	    	R15Poison.class,
	    	R15EmptyPoison.class,
	    	R15NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R16(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.hash",
	    R16Assertion.class,
	    List.of(
	    	R16Poison.class
	),
	    REGISTER, UPDATE),
	R17(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.author",
	    R17Assertion.class,
	    List.of(
	    	R17Poison.class,
	    	R17RoleMissingPoison.class,
	    	R17InstitutionMissingPoison.class,
	    	R17PersonMissingPoison.class
	),
	    REGISTER, UPDATE),
	R18(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.repositoryUniqueId",
	    R18Assertion.class,
	    List.of(
	    	R18Poison.class
	),
	    REGISTER, UPDATE),
	R19(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.size",
	    R19Assertion.class,
	    List.of(
	    	R19Poison.class
	),
	    REGISTER, UPDATE),
	R20(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.sourcePatientId",
	    R20Assertion.class,
	    List.of(
	    	R20Poison.class,
	    	R20EmptyPoison.class,
	    	R20NoValuePoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R21(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.author and DocumentEntry.homeCommunityId",
	    R21Assertion.class,
	    List.of(
	    	R21Poison.class,
	    	R21DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R22(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.author and DocumentEntry.entryUUID",
	    R22Assertion.class,
	    List.of(
	    	R22Poison.class,
	    	R22EmptyPoison.class,
	    	R22MissingPoison.class
	),
	    REGISTER, UPDATE),
	R23(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification DocumentEntry.author",
	    R23Assertion.class,
	    List.of(
	    	R23Poison.class,
	    	R23EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R25(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.author",
	    R25Assertion.class,
	    List.of(
	    	R25Poison.class,
	    	R25PersonOidPoison.class,
	    	R25PersonCfPoison.class,
	    	R25RolePoison.class,
	    	R25InstitutionPoison.class
	)),
	R26(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for DocumentEntry.classCode",
	    R26Assertion.class,
	    List.of(
	    	R26Poison.class,
	    	R26WrongValuePoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R27(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.classCode and DocumentEntry.homeCommunityId",
	    R27Assertion.class,
	    List.of(
	    	R27Poison.class,
	    	R27DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R28(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.classCode and DocumentEntry.entryUUID",
	    R28Assertion.class,
	    List.of(
	    	R28Poison.class,
	    	R28EmptyPoison.class,
	    	R28MissingPoison.class
	),
	    REGISTER, UPDATE),
	R29(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification DocumentEntry.classCode",
	    R29Assertion.class,
	    List.of(
	    	R29Poison.class,
	    	R29EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R30(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.classCode",
	    R30Assertion.class,
	    List.of(
	    	R30Poison.class,
	    	R30EmptyPoison.class,
	    	R30MissingPoison.class
	),
	    REGISTER, UPDATE),
	R31(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for DocumentEntry.confidentialityCode",
	    R31Assertion.class,
	    List.of(
	    	R31Poison.class,
	    	R31WrongValuePoison.class
	),
	    REGISTER, UPDATE),
	R32(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.confidentialityCode and DocumentEntry.entryUUID",
	    R32Assertion.class,
	    List.of(
	    	R32Poison.class,
	    	R32EmptyPoison.class,
	    	R32MissingPoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R33(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.confidentialityCode and DocumentEntry.homeCommunityId",
	    R33Assertion.class,
	    List.of(
	    	R33Poison.class,
	    	R33DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R34(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification DocumentEntry.confidentialityCode",
	    R34Assertion.class,
	    List.of(
	    	R34Poison.class,
	    	R34EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R35(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.confidentialityCode",
	    R35Assertion.class,
	    List.of(
	    	R35Poison.class,
	    	R35EmptyPoison.class,
	    	R35MissingPoison.class
	),
	    REGISTER, UPDATE),
	R36(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for DocumentEntry.eventCodeList",
	    R36Assertion.class,
	    List.of(
	    	R36Poison.class,
	    	R36WrongValuePoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R37(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.eventCodeList and DocumentEntry.homeCommunityId",
	    R37Assertion.class,
	    List.of(
	    	R37Poison.class,
	    	R37DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R38(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.eventCodeList and DocumentEntry.entryUUID",
	    R38Assertion.class,
	    List.of(
	    	R38Poison.class,
	    	R38EmptyPoison.class,
	    	R38MissingPoison.class
	),
	    REGISTER, UPDATE),
	R39(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification DocumentEntry.eventCodeList",
	    R39Assertion.class,
	    List.of(
	    	R39Poison.class,
	    	R39EmptyPoison.class,
	    	R39SecondClassificationPoison.class
	),
	    REGISTER, UPDATE),
	R40(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.eventCodeList",
	    R40Assertion.class,
	    List.of(
	    	R40Poison.class
	),
	    REGISTER, UPDATE),
	R41(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for DocumentEntry.formatCode",
	    R41Assertion.class,
	    List.of(
	    	R41Poison.class,
	    	R41WrongValuePoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R42(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.formatCode and DocumentEntry.homeCommunityId",
	    R42Assertion.class,
	    List.of(
	    	R42Poison.class,
	    	R42DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R43(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.formatCode and DocumentEntry.entryUUID",
	    R43Assertion.class,
	    List.of(
	    	R43Poison.class,
	    	R43EmptyPoison.class,
	    	R43MissingPoison.class
	),
	    REGISTER, UPDATE),
	R44(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification DocumentEntry.formatCode",
	    R44Assertion.class,
	    List.of(
	    	R44Poison.class,
	    	R44EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R45(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.formatCode",
	    R45Assertion.class,
	    List.of(
	    	R45Poison.class,
	    	R45NotAllowedPoison.class
	),
	    REGISTER, UPDATE),
	R46(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for DocumentEntry.healthcareFacilityCode",
	    R46Assertion.class,
	    List.of(
	    	R46Poison.class,
	    	R46WrongValuePoison.class
	    		),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R47(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.healthcareFacilityCode and DocumentEntry.homeCommunityId",
	    R47Assertion.class,
	    List.of(
	    	R47Poison.class,
	    	R47DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R48(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.helthcareFacilityCode and DocumentEntry.entryUUID",
	    R48Assertion.class,
	    List.of(
	    	R48Poison.class,
	    	R48EmptyPoison.class,
	    	R48MissingPoison.class
	),
	    REGISTER, UPDATE),
	R49(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification DocumentEntry.healthcareFacilityCode",
	    R49Assertion.class,
	    List.of(
    		R49Poison.class,
    		R49EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R50(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.healthcareFacilityCode",
	    R50Assertion.class,
	    List.of(
	    	R50Poison.class,
	    	R50EmptyPoison.class,
	    	R50MissingPoison.class
	),
	    REGISTER, UPDATE),
	R51(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for DocumentEntry.practiceSettingCode",
	    R51Assertion.class,
	    List.of(
	    	R51Poison.class,
	    	R51WrongValuePoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R52(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.practiceSettingCode and DocumentEntry.homeCommunityId",
	    R52Assertion.class,
	    List.of(
	    	R52Poison.class,
	    	R52DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R53(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.practiceSettingCode and DocumentEntry.entryUUID",
	    R53Assertion.class,
	    List.of(
	    	R53Poison.class,
	    	R53EmptyPoison.class,
	    	R53MissingPoison.class
	),
	    REGISTER, UPDATE),
		R54(
			    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
			    "Wrong object type of classification DocumentEntry.practiceSettingCode",
			    R54Assertion.class,
			    List.of(
			    	R54Poison.class,
			    	R54EmptyPoison.class
			),
	    REGISTER, UPDATE),
	R55(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.practiceSettingCode",
	    R55Assertion.class,
	    List.of(
	    	R55Poison.class,
	    	R55EmptyPoison.class,
	    	R55MissingPoison.class
	),
	    REGISTER, UPDATE),
	R56(
			XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
			"Wrong format data of display name for DocumentEntry.typeCode",
			R56Assertion.class,
		    List.of(
	    		R56Poison.class,
	    		R56WrongValuePoison.class
		    ),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R57(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.typeCode and DocumentEntry.homeCommunityId",
	    R57Assertion.class,
	    List.of(
	    	R57Poison.class,
	    	R57DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R58(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.typeCode and DocumentEntry.entryUUID",
	    R58Assertion.class,
	    List.of(
	    	R58Poison.class,
	    	R58EmptyPoison.class,
	    	R58MissingPoison.class
	),
	    REGISTER, UPDATE),
	R59(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification DocumentEntry.typeCode",
	    R59Assertion.class,
	    List.of(
	    	R59Poison.class,
	    	R59EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R60(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.typeCode",
	    R60Assertion.class,
	    List.of(
	    	R60Poison.class,
	    	R60EmptyPoison.class,
	    	R60MissingPoison.class
	),
	    REGISTER, UPDATE),
	R61(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing classification scheme",
	    R61Assertion.class,
	    List.of(
	    	R61Poison.class,
	    	R61EmptyPoison.class,
	    	R61SubmissionSetPoison.class
	),
	    REGISTER, UPDATE),
	R62(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong classified object for DocumentEntry.limitedMetadata",
	    R62Assertion.class,
	    List.of(
	    	R62Poison.class,
	    	R62EmptyPoison.class,
	    	R62MissingPoison.class
	),
	    REGISTER, UPDATE),
	R63(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.classCode",
	    R63Assertion.class,
	    List.of(
	    	R63Poison.class
	),
	    REGISTER, UPDATE),
	R64(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.confidentialityCode",
	    R64Assertion.class,
	    List.of(
	    	R64Poison.class
	),
	    REGISTER, UPDATE),
	R65(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.formatCode",
	    R65Assertion.class,
	    List.of(
	    	R65Poison.class,
	    	R65NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R66(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.healthcareFacilityCode",
	    R66Assertion.class,
	    List.of(
	    	R66Poison.class
	),
	    REGISTER, UPDATE),
	R67(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.practiceSettingCode",
	    R67Assertion.class,
	    List.of(
	    	R67Poison.class
	),
	    REGISTER, UPDATE),
	R68(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing typeCode",
	    R68Assertion.class,
	    List.of(
	    	R68Poison.class
	),
	    REGISTER, UPDATE),
	R69(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for DocumentEntry.patientId",
	    R69Assertion.class,
	    List.of(
	    	R69Poison.class,
	    	R69EmptyPoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R70(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.patientId and DocumentEntry.homeCommunityId",
	    R70Assertion.class,
	    List.of(
	    	R70Poison.class,
	    	R70DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R71(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.patientId and DocumentEntry.entryUUID",
	    R71Assertion.class,
	    List.of(
	    	R71Poison.class,
	    	R71EmptyPoison.class,
	    	R71MissingPoison.class
	),
	    REGISTER, UPDATE),
	R72(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification DocumentEntry.patientId",
	    R72Assertion.class,
	    List.of(
	    	R72Poison.class,
	    	R72EmptyPoison.class
		),
	    REGISTER, UPDATE),
	R73(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.patientId",
	    R73Assertion.class,
	    List.of(
	    	R73Poison.class,
	    	R73EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R74(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing name for DocumentEntry.patientId",
	    R74Assertion.class,
	    List.of(
	    	R74Poison.class
	),
	    REGISTER, UPDATE),
	R75(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between DocumentEntry.patientId and DocumentEntry.sourcePatientId",
	    R75Assertion.class,
	    List.of(
	    	R75Poison.class,
	    	R75SourcePatientIdMissingPoison.class
	),
	    REGISTER, UPDATE),
	R76(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for DocumentEntry.uniqueId",
	    R76Assertion.class,
	    List.of(
	    	R76Poison.class,
	    	R76EmptyPoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R77(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of DocumentEntry.uniqueId and DocumentEntry.homeCommunityId",
	    R77Assertion.class,
	    List.of(
	    	R77Poison.class,
	    	R77DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R78(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of DocumentEntry.uniqueId and DocumentEntry.entryUUID",
	    R78Assertion.class,
	    List.of(
	    	R78Poison.class,
	    	R78EmptyPoison.class,
	    	R78MissingPoison.class
	),
	    REGISTER, UPDATE),
	R79(
		    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
		    "Wrong object type of classification DocumentEntry.uniqueId",
		    R79Assertion.class,
		    List.of(
		    	R79Poison.class,
		    	R79EmptyPoison.class
		),
	    REGISTER, UPDATE),
	R80(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.uniqueId",
	    R80Assertion.class,
	    List.of(
	    	R80Poison.class,
	    	R80RegionPoison.class,
	    	R80LeadingZeroPoison.class,
	    	R80BranchPoison.class,
	    	R80OidPoison.class,
	    	R80SistemaTsPoison.class,
	    	R80ExtensionPoison.class
	)),
	R81(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing name for DocumentEntry.uniqueId",
	    R81Assertion.class,
	    List.of(
	    	R81Poison.class
	),
	    REGISTER, UPDATE),
	R82(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing identification scheme",
	    R82Assertion.class,
	    List.of(
	    	R82Poison.class,
	    	R82EmptyPoison.class,
	    	R82SubmissionSetPoison.class,
	    	R82WrongSchemePoison.class
	),
	    REGISTER, UPDATE),
	R83(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.patientId",
	    R83Assertion.class,
	    List.of(
	    	R83Poison.class,
	    	R83NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R84(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.uniqueId",
	    R84Assertion.class,
	    List.of(
	    	R84Poison.class,
	    	R84NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R85(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing SubmissionSet.entryUUID",
	    R85Assertion.class,
	    List.of(
	    	R85Poison.class,
	    	R85EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R86(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of submission set",
	    R86Assertion.class,
	    List.of(
	    	R86Poison.class,
	    	R86EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R87(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing SubmissionSet.submissionTime",
	    R87Assertion.class,
	    List.of(
	    	R87Poison.class,
	    	R87EmptyPoison.class,
	    	R87NoValuePoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R88(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of SubmissionSet.author and SubmissionSet.homeCommunityId",
	    R88Assertion.class,
	    List.of(
	    	R88Poison.class,
	    	R88DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R89(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of SubmissionSet.author and SubmissionSet.entryUUID",
	    R89Assertion.class,
	    List.of(
	    	R89Poison.class,
	    	R89EmptyPoison.class,
	    	R89MissingPoison.class
	),
	    REGISTER, UPDATE),
	R90(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification SubmissionSet.author",
	    R90Assertion.class,
	    List.of(
	    	R90Poison.class,
	    	R90EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R91(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of SubmissionSet.author",
	    R91Assertion.class,
	    List.of(
	    	R91Poison.class,
	    	R91PersonOidPoison.class,
	    	R91PersonCfPoison.class,
	    	R91RolePoison.class,
	    	R91InstitutionPoison.class
	)),
	R92(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for SubmissionSet.contentTypeCode",
	    R92Assertion.class,
	    List.of(
	    	R92Poison.class,
	    	R92WrongValuePoison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R93(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of SubmissionSet.contentTypeCode and SubmissionSet.homeCommunityId",
	    R93Assertion.class,
	    List.of(
	    	R93Poison.class,
	    	R93DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R94(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of SubmissionSet.contentTypeCode and SubmissionSet.entryUUID",
	    R94Assertion.class,
	    List.of(
	    	R94Poison.class,
	    	R94EmptyPoison.class,
	    	R94MissingPoison.class
	),
	    REGISTER, UPDATE),
	R95(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification SubmissionSet.contentTypeCode",
	    R95Assertion.class,
	    List.of(
	    	R95Poison.class,
	    	R95EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R96(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of SubmissionSet.contentTypeCode",
	    R96Assertion.class,
	    List.of(
	    	R96Poison.class,
	    	R96EmptyPoison.class,
	    	R96MissingPoison.class
	),
	    REGISTER, UPDATE),
	R97(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong classified object for SubmissionSet.limitedMetadata",
	    R97Assertion.class,
	    List.of(
	    	R97Poison.class,
	    	R97EmptyPoison.class,
	    	R97MissingPoison.class
	),
	    REGISTER, UPDATE),
	R98(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing SubmissionSet.contentType",
	    R98Assertion.class,
	    List.of(
	    	R98Poison.class,
	    	R98OutsideSubmissionSetPoison.class,
	    	R98ExtrinsicObjectPoison.class
	),
	    REGISTER, UPDATE),
	R99(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for SubmissionSet.patientId",
	    R99Assertion.class,
	    List.of(
	    	R99Poison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R100(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of SubmissionSet.patientId and SubmissionSet.homeCommunityId",
	    R100Assertion.class,
	    List.of(
	    	R100Poison.class,
	    	R100DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R101(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of SubmissionSet.patientId and SubmissionSet.entryUUID",
	    R101Assertion.class,
	    List.of(
	    	R101Poison.class,
	    	R101EmptyPoison.class,
	    	R101MissingPoison.class
	),
	    REGISTER, UPDATE),
	R102(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification SubmissionSet.patientId",
	    R102Assertion.class,
	    List.of(
	    	R102Poison.class,
	    	R102EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R103(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of SubmissionSet.patientId",
	    R103Assertion.class,
	    List.of(
	    	R103Poison.class
	),
	    REGISTER, UPDATE),
	R104(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing name for SubmissionSet.patientId",
	    R104Assertion.class,
	    List.of(
	    	R104Poison.class
	),
	    REGISTER, UPDATE),
	R105(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for SubmissionSet.sourceId",
	    R105Assertion.class,
	    List.of(
	    	R105Poison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R106(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of SubmissionSet.sourceId and SubmissionSet.homeCommunityId",
	    R106Assertion.class,
	    List.of(
	    	R106Poison.class,
	    	R106DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R107(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of SubmissionSet.sourceId and SubmissionSet.entryUUID",
	    R107Assertion.class,
	    List.of(
	    	R107Poison.class,
	    	R107EmptyPoison.class,
	    	R107MissingPoison.class
	),
	    REGISTER, UPDATE),
	R108(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification SubmissionSet.sourceId",
	    R108Assertion.class,
	    List.of(
	    	R108Poison.class,
	    	R108EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R109(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of SubmissionSet.sourceId",
	    R109Assertion.class,
	    List.of(
	    	R109Poison.class,
	    	R109LeadingZeroPoison.class,
	    	R109OrganizationPoison.class,
	    	R109BranchPoison.class,
	    	R109SuffixPoison.class
	)),
	R110(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing name for SubmissionSet.sourceId",
	    R110Assertion.class,
	    List.of(
	    	R110Poison.class
	),
	    REGISTER, UPDATE),
	R111(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format data of display name for SubmissionSet.uniqueId",
	    R111Assertion.class,
	    List.of(
    		R111Poison.class
	),
	    REGISTER, UPDATE),
	// disattivata: il gateway non valorizza homeCommunityId
	R112(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between homeCommunityId of SubmissionSet.uniqueId and SubmissionSet.homeCommunityId",
	    R112Assertion.class,
	    List.of(
	    	R112Poison.class,
	    	R112DifferentPoison.class
	),
	    REGISTER, UPDATE),
	R113(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between classifiedObject of SubmissionSet.uniqueId and SubmissionSet.entryUUID",
	    R113Assertion.class,
	    List.of(
	    	R113Poison.class,
	    	R113EmptyPoison.class,
	    	R113MissingPoison.class
	),
	    REGISTER, UPDATE),
	R114(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong object type of classification SubmissionSet.uniqueId",
	    R114Assertion.class,
	    List.of(
	    	R114Poison.class,
	    	R114EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R115(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of SubmissionSet.uniqueId",
	    R115Assertion.class,
	    List.of(
	    	R115Poison.class,
	    	R115PrefixPoison.class,
	    	R115BranchPoison.class,
	    	R115InstancePoison.class,
	    	R115NonNumericPoison.class
	)),
	R116(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing name for SubmissionSet.uniqueId",
	    R116Assertion.class,
	    List.of(
	    	R116Poison.class
	),
	    REGISTER, UPDATE),
	R117(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing SubmissionSet.patientId",
	    R117Assertion.class,
	    List.of(
	    	R117Poison.class,
	    	R117NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R118(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing SubmissionSet.sourceId",
	    R118Assertion.class,
	    List.of(
	    	R118Poison.class,
	    	R118NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R119(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing SubmissionSet.uniqueId",
	    R119Assertion.class,
	    List.of(
	    	R119Poison.class,
	    	R119NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R146(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "SubmissionSet $SUBMISSIONSET_ID$ not associated to an object",
	    R146Assertion.class,
	    List.of(
	    	R146Poison.class,
	    	R146EmptyPoison.class,
	    	R146MissingPoison.class
	),
	    REGISTER, UPDATE),
	R148(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing SubmissionSetStatus slot for SubmissionSet",
	    R148Assertion.class,
	    List.of(
	    	R148Poison.class,
	    	R148MissingPoison.class,
	    	R148NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R149(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.status",
	    R149Assertion.class,
	    List.of(
	    	R149Poison.class,
	    	R149EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R150(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between patientId of SubmissionSet and patientId of DocumentEntry",
	    R150Assertion.class,
	    List.of(
	    	R150Poison.class
	),
	    REGISTER, UPDATE),
	R153(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing association with SubmissionSet",
	    R153Assertion.class,
	    List.of(
	    	R153Poison.class
	),
	    REGISTER, UPDATE),
	R154(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "DocumentEntry $DOCUMENTENTRYUUID$ not associated to an object",
	    R154Assertion.class,
	    List.of(
	    	R154Poison.class,
	    	R154TargetPoison.class,
	    	R154TargetMissingPoison.class
	),
	    REGISTER, UPDATE),
	R156(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of title: it is empty",
	    R156Assertion.class,
	    List.of(
	    	R156Poison.class,
	    	R156NoLocalizedStringPoison.class
	),
	    REGISTER, UPDATE),
	R158(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.status",
	    R158Assertion.class,
	    List.of(
	    	R158Poison.class
	),
	    REGISTER, UPDATE),
	R159(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of entryUUID",
	    R159Assertion.class,
	    List.of(
	    	R159Poison.class,
	    	R159SpacePoison.class
	),
	    REGISTER, UPDATE),
	R160(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.mimeType",
	    R160Assertion.class,
	    List.of(
	    	R160Poison.class
	),
	    REGISTER, UPDATE),
	R161(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of comments: it is empty",
	    R161Assertion.class,
	    List.of(
	    	R161Poison.class,
	    	R161NoValuePoison.class,
	    	R161MissingPoison.class
	)),
	R162(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.creationTime",
	    R162Assertion.class,
	    List.of(
	    	R162Poison.class
	),
	    REGISTER, UPDATE),
	R163(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of hash: it is empty, or length greater than 256 characters",
	    R163Assertion.class,
	    List.of(
    		R163Poison.class,
    		R163EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R164(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of languageCode: only it-IT is accepted",
	    R164Assertion.class,
	    List.of(
	    	R164Poison.class,
	    	R164EmptyPoison.class,
	    	R164MissingPoison.class
	),
	    REGISTER, UPDATE),
	R166(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of referendIdList",
	    R166Assertion.class,
	    List.of(
	    	R166Poison.class,
	    	R166OidPoison.class,
	    	R166TypePoison.class,
	    	R166AccessionPoison.class
	),
	    REGISTER),
	R167(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of repositoryUniqueId: it is empty",
	    R167Assertion.class,
	    List.of(
	    	R167Poison.class,
	    	R167NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R168(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.serviceStartTime",
	    R168Assertion.class,
	    List.of(
	    	R168Poison.class,
	    	R168EmptyPoison.class,
	    	R168AfterStopPoison.class
	),
	    REGISTER, UPDATE),
	R169(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.serviceStopTime",
	    R169Assertion.class,
	    List.of(
	    	R169FormatPoison.class,
	    	R169EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R170(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of size: it is empty",
	    R170Assertion.class,
	    List.of(
	    	R170Poison.class
	),
	    REGISTER, UPDATE),
	R171(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format of DocumentEntry.sourcePatientId",
	    R171Assertion.class,
	    List.of(
	    	R171Poison.class
	),
	    REGISTER, UPDATE),
	R173(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of authorInstitution",
	    R173Assertion.class,
	    List.of(
	    	R173NamePoison.class,
	    	R173OidPoison.class,
	    	R173OidEmptyPoison.class,
	    	R173OidNotAllowedPoison.class,
	    	R173IdPoison.class,
	    	R173SubmissionSetPoison.class,
	    	R173SubmissionSetEmptyPoison.class
	),
	    REGISTER, UPDATE),
	R174(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format value of authorInstitution",
	    R174Assertion.class,
	    List.of(
	    	R174Poison.class,
	    	R174EmptyPoison.class,
	    	R174MissingPoison.class,
	    	R174SubmissionSetNoValuePoison.class
	),
	    REGISTER, UPDATE),
	R175(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of authorPerson: it is empty",
	    R175Assertion.class,
	    List.of(
	    	R175Poison.class,
	    	R175NoValuePoison.class,
	    	R175SubmissionSetPoison.class,
	    	R175SubmissionSetNoValuePoison.class
	),
	    REGISTER, UPDATE),
	R176(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format value of authorPerson",
	    R176Assertion.class,
	    List.of(
	    	R176Poison.class
	)),
	R177(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of authorRole: it is empty",
	    R177Assertion.class,
	    List.of(
	    	R177Poison.class,
	    	R177NoValuePoison.class,
	    	R177SubmissionSetPoison.class
	),
	    REGISTER, UPDATE),
	R179(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "authorRole specified not known",
	    R179Assertion.class,
	    List.of(
	    	R179Poison.class,
	    	R179LowerCasePoison.class,
	    	R179SubmissionSetPoison.class
	),
	    REGISTER, UPDATE),
	R180(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of authorSpecialty: it is empty",
	    R180Assertion.class,
	    List.of(
	    	R180Poison.class,
	    	R180NoValuePoison.class,
	    	R180SubmissionSetPoison.class
	),
	    REGISTER, UPDATE),
	R182(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of authorTelecommunication: it is empty",
	    R182Assertion.class,
	    List.of(
	    	R182Poison.class,
	    	R182NoValuePoison.class,
	    	R182SubmissionSetPoison.class
	),
	    REGISTER, UPDATE),
	R185(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of the coding scheme of classCode: it is empty",
	    R185Assertion.class,
	    List.of(
    		R185Poison.class,
    		R185MissingPoison.class,
    		R185NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R186(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of classCode: it is empty",
	    R186Assertion.class,
	    List.of(
    		R186Poison.class
	),
	    REGISTER, UPDATE),
	R187(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of the coding scheme of confidentialityCode: it is empty",
	    R187Assertion.class,
	    List.of(
    		R187Poison.class,
    		R187MissingPoison.class,
    		R187NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R189(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of the coding scheme of eventCodeList: it is empty",
	    R189Assertion.class,
	    List.of(
    		R189Poison.class,
    		R189MissingPoison.class,
    		R189NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R190(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing SubmissionSet.status",
	    R190Assertion.class,
	    List.of(
	    	R190Poison.class,
	    	R190EmptyPoison.class
	),
	    REGISTER, UPDATE),
	R191(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of the coding scheme of formatCode: it is empty",
	    R191Assertion.class,
	    List.of(
    		R191Poison.class,
    		R191MissingPoison.class,
    		R191NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R192(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of formatCode: it is empty",
	    R192Assertion.class,
	    List.of(
    		R192Poison.class
	),
	    REGISTER, UPDATE),
	R193(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of the coding scheme of healthcareFacilityCode: it is empty",
	    R193Assertion.class,
	    List.of(
    		R193Poison.class,
    		R193MissingPoison.class,
    		R193NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R194(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of healthcareFacilityCode: it is empty",
		R194Assertion.class,
	    List.of(
    		R194Poison.class
	),
	    REGISTER, UPDATE),
	R195(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of the coding scheme of practiceSettingCode: it is empty",
	    R195Assertion.class,
	    List.of(
    		R195Poison.class,
    		R195MissingPoison.class,
    		R195NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R196(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of practiceSettingCode: it is empty",
	    R196Assertion.class,
	    List.of(
    		R196Poison.class
	),
	    REGISTER, UPDATE),
	R197(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.typeCode: it is empty",
	    R197Assertion.class,
	    List.of(
    		R197Poison.class
	),
	    REGISTER, UPDATE),
	R198(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value format of DocumentEntry.typeCode: only LOINC coding scheme is accepted",
	    R198Assertion.class,
	    List.of(
	    	R198Poison.class,
	    	R198EmptyPoison.class,
	    	R198MissingPoison.class
	),
	    REGISTER, UPDATE),
	R199(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format of DocumentEntry.patientId",
	    R199Assertion.class,
	    List.of(
	    	R199Poison.class
	),
	    REGISTER, UPDATE),
	R200(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of uniqueId: it is empty",
	    R200Assertion.class,
	    List.of(
	    	R200Poison.class,
	    	R200SubmissionSetPoison.class
	),
	    REGISTER, UPDATE),
	R201(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value format of SubmissionSet.status",
	    R201Assertion.class,
	    List.of(
	    	R201Poison.class
	),
	    REGISTER, UPDATE),
	R203(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong format of SubmissionSet.submissionTime",
	    R203Assertion.class,
	    List.of(
	    	R203Poison.class
	),
	    REGISTER, UPDATE),
	R204(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of the coding scheme of contentTypeCode: it is empty",
	    R204Assertion.class,
	    List.of(
    		R204Poison.class,
    		R204MissingPoison.class,
    		R204NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R205(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of contentTypeCode: it is empty",
	    R205Assertion.class,
	    List.of(
    		R205Poison.class
	),
	    REGISTER, UPDATE),
	R206(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of sourceId: it is empty",
	    R206Assertion.class,
	    List.of(
    		R206Poison.class
	),
	    REGISTER, UPDATE),
	R210(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of codeList: it is empty",
	    R210Assertion.class,
	    List.of(
	    	R210Poison.class,
	    	R210NoValuePoison.class,
	    	R210SecondClassificationPoison.class
	),
	    REGISTER, UPDATE),
	R211(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value format of DocumentEntry.uniqueId name",
	    R211Assertion.class,
	    List.of(
	    	R211Poison.class,
	    	R211EmptyPoison.class,
	    	R211MissingPoison.class
	),
	    REGISTER, UPDATE),
	R212(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value format of SubmissionSet.patientId name",
	    R212Assertion.class,
	    List.of(
	    	R212Poison.class,
	    	R212EmptyPoison.class,
	    	R212MissingPoison.class
	),
	    REGISTER, UPDATE),
	R213(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value format of SubmissionSet.sourceId name",
	    R213Assertion.class,
	    List.of(
	    	R213Poison.class,
	    	R213EmptyPoison.class,
	    	R213MissingPoison.class
	),
	    REGISTER, UPDATE),
	R214(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value format of SubmissionSet.uniqueId name",
	    R214Assertion.class,
	    List.of(
	    	R214Poison.class,
	    	R214EmptyPoison.class,
	    	R214MissingPoison.class
	),
	    REGISTER, UPDATE),
	R217(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value format of DocumentEntry.patientId name",
	    R217Assertion.class,
	    List.of(
	    	R217Poison.class,
	    	R217EmptyPoison.class,
	    	R217MissingPoison.class
	),
	    REGISTER, UPDATE),
	R218(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of DocumentEntry.RepositoryUniqueID",
	    R218Assertion.class,
	    List.of(
	    	R218Poison.class
	),
	    REGISTER, UPDATE),
	R219(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing SubmissionSet.author",
	    R219Assertion.class,
	    List.of(
	    	R219Poison.class,
	    	R219RoleMissingPoison.class,
	    	R219InstitutionMissingPoison.class,
	    	R219PersonMissingPoison.class
	),
	    REGISTER, UPDATE),
	R226(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Missing DocumentEntry.referenceIdList for SSN Document",
	    R226Assertion.class,
	    List.of(
	    	R226Poison.class,
	    	R226SpecialisticaPoison.class,
	    	R226NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R227(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Mismatch between the value of XDSDocumentEntry.confidentialityCode and XDSDocumentEntry.eventCodeList, or between XDSDocumentEntry.eventCodeList and Diagnosis code for the prescription.",
	    R227Assertion.class,
	    List.of(
	    	R227Poison.class,
	    	R227NoEventCodePoison.class,
	    	R227DeOscuramentoPoison.class
	),
	    REGISTER),
	R228(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of Slot, the required value is not set: administrativeRequest.",
	    R228Assertion.class,
	    List.of(
	    	R228Poison.class
	),
	    REGISTER, UPDATE),
	R229(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of Slot, the required value is not set: documentSigned",
	    R229Assertion.class,
	    List.of(
	    	R229Poison.class
	),
	    REGISTER, UPDATE),
	R230(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of Slot, the required value is not set: SubjectApplication",
	    R230Assertion.class,
	    List.of(
	    	R230Poison.class,
	    	R230NoValuePoison.class
	),
	    REGISTER, UPDATE),
	R231(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of Slot administrativeRequest",
	    R231Assertion.class,
	    List.of(
	    	R231Poison.class
	),
	    REGISTER, UPDATE),
	R232(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of Slot documentSigned",
	    R232Assertion.class,
	    List.of(
	    	R232Poison.class,
	    	R232MismatchPoison.class,
	    	R232CodeOnlyPoison.class
	),
	    REGISTER, UPDATE),
	R233(
	    XDSFaultTypeEnum.XDS_REGISTRY_ERROR_REGISTER,
	    "Wrong value of Slot SubjectApplication",
	    R233Assertion.class,
	    List.of(
	    	R233Poison.class,
	    	R233EmptyComponentPoison.class,
	    	R233ExtraComponentPoison.class
	),
	    REGISTER, UPDATE),
	D1(
	    XDSFaultTypeEnum.UNRESOLVED_REFERENCE_EXCEPTION,
	    "Missing body",
	    D1Assertion.class,
	    List.of(
	    	D1Poison.class
	),
	    DELETE),
	D2(
	    XDSFaultTypeEnum.UNRESOLVED_REFERENCE_EXCEPTION,
	    "Missing ObjectRefList",
	    D2Assertion.class,
	    List.of(
	    	D2Poison.class
	),
	    DELETE),
	D4(
	    XDSFaultTypeEnum.UNRESOLVED_REFERENCE_EXCEPTION,
	    "ObjectRefList is empty",
	    D4Assertion.class,
	    List.of(
	    	D4Poison.class
	),
	    DELETE),
	D5(
	    XDSFaultTypeEnum.UNRESOLVED_REFERENCE_EXCEPTION,
	    "Missing ObjectRef id",
	    D5Assertion.class,
	    List.of(
	    	D5Poison.class,
	    	D5EmptyPoison.class,
	    	D5SecondRefPoison.class
	),
	    DELETE),
	D6(
	    XDSFaultTypeEnum.UNRESOLVED_REFERENCE_EXCEPTION,
	    "Wrong value of ObjectRef id: it must start with urn:uuid:",
	    D6Assertion.class,
	    List.of(
	    	D6Poison.class,
	    	D6OidPoison.class,
	    	D6SecondRefPoison.class
	),
	    DELETE)
    ;
	

	private final XDSFaultTypeEnum fault;
    private final String message;
    private final Class<? extends AbstractShieldAssertion> assertion;
    private final List<Class<? extends AbstractShieldPoison>> mutations;
    /** Tipi di richiesta su cui la regola viene valutata. */
    private final Set<ShieldOperationEnum> operations;

    /**
     * @param operations tipi di richiesta su cui la regola viene valutata. Se non se ne indica nessuno la regola è
     *                   disattivata: resta definita ma non viene mai eseguita
     */
    XDSFaultEnum(XDSFaultTypeEnum fault, String message, Class<? extends AbstractShieldAssertion> assertion,
            List<Class<? extends AbstractShieldPoison>> mutations, ShieldOperationEnum... operations) {
        this.fault = fault;
        this.message = message;
        this.assertion = assertion;
        this.mutations = mutations;
        this.operations = operations == null || operations.length == 0
                ? Collections.emptySet()
                : Collections.unmodifiableSet(EnumSet.copyOf(Arrays.asList(operations)));
    }

    /** {@code true} se la regola va valutata sul tipo di richiesta indicato. */
    public boolean appliesTo(ShieldOperationEnum operation) {
        return operations.contains(operation);
    }

    /** {@code true} se la regola è disattivata (nessun tipo di richiesta associato): non viene mai eseguita. */
    public boolean isDisabled() {
        return operations.isEmpty();
    }
}
