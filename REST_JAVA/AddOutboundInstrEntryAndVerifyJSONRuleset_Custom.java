package com.infosys.ci.rest.core.deposits.ruleset.v1_0;

import com.infosys.ci.common.FIObjectHash;
import com.infosys.ci.common.LogManager;
import com.infosys.ci.ons.cistruct.AddOutboundInstrEntryAndVerifyRq;
import com.infosys.ci.ons.cistruct.AddOutboundInstrEntryAndVerifyRs;
import java.util.Map;

public class AddOutboundInstrEntryAndVerifyJSONRuleset_Custom {
  public static void mapRequestCustomFields(Map pathParamMap, Map queryParamMap, Map bodyParamMap, AddOutboundInstrEntryAndVerifyRq reqObj) {
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom: mapReqCustomFields:: mapping custom data");
    FIObjectHash objHash = reqObj.getCustomData();
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom: mapReqCustomFields:: mapping custom data objHash" + bodyParamMap);
    String TransitKey = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.TransitKey");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: TransitKey::" + TransitKey);
    objHash.put("TransitKey", TransitKey);
    reqObj.setCustomData(objHash);
    String SecurityCode = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.SecurityCode");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: SecurityCode::" + SecurityCode);
    objHash.put("SecurityCode", SecurityCode);
    reqObj.setCustomData(objHash);
    String SecurityFolio = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.SecurityFolio");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: SecurityFolio::" + SecurityFolio);
    objHash.put("SecurityFolio", SecurityFolio);
    reqObj.setCustomData(objHash);
    String BranchId = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.BranchId");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: BranchId::" + BranchId);
    objHash.put("BranchId", BranchId);
    reqObj.setCustomData(objHash);
    String Terminal = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.Terminal");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: Terminal::" + Terminal);
    objHash.put("Terminal", Terminal);
    reqObj.setCustomData(objHash);
    String User = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.User");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: User::" + User);
    objHash.put("User", User);
    reqObj.setCustomData(objHash);
    String FreeText1 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText1");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText1::" + FreeText1);
    objHash.put("FreeText1", FreeText1);
    reqObj.setCustomData(objHash);
    String FreeText2 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText2");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText2::" + FreeText2);
    objHash.put("FreeText2", FreeText2);
    reqObj.setCustomData(objHash);
    String FreeText3 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText3");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText3::" + FreeText3);
    objHash.put("FreeText3", FreeText3);
    reqObj.setCustomData(objHash);
    String FreeText4 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText4");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText4::" + FreeText4);
    objHash.put("FreeText4", FreeText4);
    reqObj.setCustomData(objHash);
    String FreeText5 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText5");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText5::" + FreeText5);
    objHash.put("FreeText5", FreeText5);
    reqObj.setCustomData(objHash);
    String FreeText6 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText6");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText6::" + FreeText6);
    objHash.put("FreeText6", FreeText6);
    reqObj.setCustomData(objHash);
    String FreeText7 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText7");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText7::" + FreeText7);
    objHash.put("FreeText7", FreeText7);
    reqObj.setCustomData(objHash);
    String FreeText8 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText8");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText8::" + FreeText8);
    objHash.put("FreeText8", FreeText8);
    reqObj.setCustomData(objHash);
    String FreeText9 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText9");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText9::" + FreeText9);
    objHash.put("FreeText9", FreeText9);
    reqObj.setCustomData(objHash);
    String FreeText10 = (String)bodyParamMap.get("AddOutboundInstrEntryAndVerifyRq.FreeText10");
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields: FreeText10::" + FreeText10);
    objHash.put("FreeText10", FreeText10);
    reqObj.setCustomData(objHash);
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyJSONRuleset_Custom:: mapRequestCustomFields:customdata set");
  }
  
  public static void mapRespCustomFields(Map responseFIHeaderMap, Map responseFIBodyMap, Map paginationDataMap, Map errorResponseMap, AddOutboundInstrEntryAndVerifyRs respObj) {}
}
