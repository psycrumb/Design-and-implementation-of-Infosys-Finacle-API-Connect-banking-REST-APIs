package com.infosys.ci.rest.core.deposits.ruleset.v1_0;

import com.infosys.ci.common.CIFatalException;
import com.infosys.ci.common.CINonFatalException;
import com.infosys.ci.common.CIUserInfo;
import com.infosys.ci.common.LogManager;
import com.infosys.ci.fiusb.mengine.IRuleSetContext;
import com.infosys.ci.json.common.FINResponseJSONCreatorBase;
import com.infosys.ci.ons.cistruct.AddOutboundInstrEntryAndVerifyRs;
import com.infosys.fiapi.common.IRuleset;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

public class AddOutboundInstrEntryAndVerifyRes_FIVO_JSON extends FINResponseJSONCreatorBase implements IRuleset {
  public HashMap translate(IRuleSetContext ctx, HashMap msg) throws CIFatalException, CINonFatalException {
    String errData = null;
    AddOutboundInstrEntryAndVerifyRs ciOutStruct = null;
    try {
      this.ciUserInfo = (CIUserInfo)msg.get("CIUSERINFO_OBJECT");
      if (Integer.parseInt((String)msg.get("ERRORFLAG")) == 0) {
        ciOutStruct = (AddOutboundInstrEntryAndVerifyRs)msg.get("RESPONSEMESSSAGE");
        this.fiIncidentInfo = ciOutStruct.getFIIncidentInfo();
        this.responseFIHeaderMap = getFIJSONRepHeadermap(this.ciUserInfo, this.fiIncidentInfo, true);
        this.responseFIBodyMap = getFIJSONBodyMap(this.ciUserInfo, ciOutStruct);
      } else {
        this.responseFIHeaderMap = getFIJSONRepHeadermap(this.ciUserInfo, this.fiIncidentInfo, false);
        this.outMsg.put("ERRORFLAG", Integer.valueOf(Integer.parseInt((String)msg.get("ERRORFLAG"))));
        Exception exp = (Exception)msg.get("RESPONSEMESSSAGE");
        this.errorResponseMap = generateErrorResponseMap(exp, this.ciUserInfo, this.fiIncidentInfo);
      } 
      this.responsevo.setPaginationReq(false);
    } catch (Exception exp) {
      LogManager.logError("Error while translating JSON to FI Value   Object", exp);
      if (exp instanceof CINonFatalException) {
        CINonFatalException cinfe = (CINonFatalException)exp;
        LogManager.logError("CINonFatalException while translating JSON to FI Value   Object", (Throwable)cinfe);
        throw cinfe;
      } 
      if (exp instanceof CIFatalException) {
        CIFatalException cife = (CIFatalException)exp;
        LogManager.logError("CINonFatalException while translating JSON to FI Value   Object", (Throwable)cife);
        throw cife;
      } 
      throw new CIFatalException("9999", "FIPO", exp);
    } 
    generateCustomFieldsInMap(ciOutStruct.getCustomData());
    AddOutboundInstrEntryAndVerifyJSONRuleset_Custom.mapRespCustomFields(this.responseFIHeaderMap, this.responseFIBodyMap, this.paginationDataMap, this.errorResponseMap, ciOutStruct);
    generateRespJSONString();
    LogManager.logDebug("AddOutboundInstrEntryAndVerifyRes__FIVO__FINXML::translate - Returning output message [" + this.outMsg + "].");
    return this.outMsg;
  }
  
  private Map getFIJSONBodyMap(CIUserInfo ciUserInfo, AddOutboundInstrEntryAndVerifyRs respObj) {
    Map<Object, Object> respFIBodyMap = new HashMap<>();
    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");
    for (int index = 0; index < (respObj.getPymtSrlNumLL()).length; index++) {
      if (nullCheckString(respObj.getPymtSrlNumLL()[index].getPymtEntryInstrGeneralDtls().getPymtEntryInstrGenDtls().getPymntEntrySrlNum()))
        respFIBodyMap.put("AddOutboundInstrEntryAndVerifyRs.pymtSrlNumLL[" + index + "].pymtEntryInstrGeneralDtls.PymtEntryInstrGenDtls.pymntEntrySrlNum", respObj.getPymtSrlNumLL()[index].getPymtEntryInstrGeneralDtls().getPymtEntryInstrGenDtls().getPymntEntrySrlNum()); 
      if (nullCheckString(respObj.getPymtSrlNumLL()[index].getPymtSerialNum()))
        respFIBodyMap.put("AddOutboundInstrEntryAndVerifyRs.pymtSrlNumLL[" + index + "].pymtSerialNum", respObj.getPymtSrlNumLL()[index].getPymtSerialNum()); 
      for (int index1 = 0; index1 < (respObj.getPymtSrlNumLL()[index].getPymtInstrGeneralDtlsLL()).length; index1++) {
        if (nullCheckString(respObj.getPymtSrlNumLL()[index].getPymtInstrGeneralDtlsLL()[index1].getPymtInstrGeneralDtls().getPymtEntrySrlNum()))
          respFIBodyMap.put("AddOutboundInstrEntryAndVerifyRs.pymtSrlNumLL[" + index + "].pymtInstrGeneralDtlsLL[" + index1 + "].pymtInstrGeneralDtls.pymtEntrySrlNum", respObj.getPymtSrlNumLL()[index].getPymtInstrGeneralDtlsLL()[index1].getPymtInstrGeneralDtls().getPymtEntrySrlNum()); 
        if (nullCheckString(respObj.getPymtSrlNumLL()[index].getPymtInstrGeneralDtlsLL()[index1].getPymtGenSerialNum()))
          respFIBodyMap.put("AddOutboundInstrEntryAndVerifyRs.pymtSrlNumLL[" + index + "].pymtInstrGeneralDtlsLL[" + index1 + "].pymtGenSerialNum", respObj.getPymtSrlNumLL()[index].getPymtInstrGeneralDtlsLL()[index1].getPymtGenSerialNum()); 
      } 
    } 
    return respFIBodyMap;
  }
}
