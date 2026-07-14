package com.infosys.ci.rest.core.deposits.ruleset.v1_0;

import com.infosys.ci.common.CIFatalException;
import com.infosys.ci.common.CINonFatalException;
import com.infosys.ci.common.LogManager;
import com.infosys.ci.fiusb.mengine.IRuleSetContext;
import com.infosys.ci.json.common.FINJSONParserBase;
import com.infosys.ci.ons.cistruct.AddOutboundInstrEntryAndVerifyRq;
import com.infosys.ci.ons.cistruct.instrGeneralDtlsLL;
import com.infosys.ci.ons.cistruct.instrSetDtlsLL;
import com.infosys.fiapi.common.IRuleset;
import java.util.HashMap;
import java.util.Map;

public class AddOutboundInstrEntryAndVerifyReq_JSON_FIVO extends FINJSONParserBase implements IRuleset {
  private AddOutboundInstrEntryAndVerifyRq reqObj = new AddOutboundInstrEntryAndVerifyRq();
  
  private static Map arraySizeMap = new HashMap<>();
  
  private String data = null;
  
  public HashMap<String, Object> translate(IRuleSetContext ctx, HashMap<String, Object> msg) throws CIFatalException, CINonFatalException {
    try {
      setIsGenCode();
      processRequest(msg);
    } catch (Throwable e) {
      LogManager.logError("Error while translating JSON to FI Value   Object", e);
      if (e instanceof CINonFatalException) {
        CINonFatalException cinfe = (CINonFatalException)e;
        LogManager.logError("CINonFatalException while translating JSON to FI Value   Object", (Throwable)cinfe);
        throw cinfe;
      } 
      if (e instanceof CIFatalException) {
        CIFatalException cife = (CIFatalException)e;
        LogManager.logError("CINonFatalException while translating JSON to FI Value   Object", (Throwable)cife);
        throw cife;
      } 
      throw new CIFatalException("9999", "FIPO", e);
    } 
    this.reqObj.setCustomData(this.serviceCustomData);
    this.reqObj.setFIIncidentInfo(this.fiIncidentInfo);
    AddOutboundInstrEntryAndVerifyJSONRuleset_Custom.mapRequestCustomFields(this.pathParamMap, this.queryparamMap, this.reqBodyParamsMap, this.reqObj);
    HashMap<String, Object> outMsg = new HashMap<>();
    outMsg.put("MESSAGETYPE", 
        "JVO");
    outMsg.put("MESSAGEFORMAT", 
        "FIVO");
    outMsg.put("CIUSERINFO_OBJECT", this.ciUserInfo);
    outMsg.put("REQUESTMESSSAGE", this.reqObj);
    return outMsg;
  }
  
  protected void populatePathParams() throws Exception {}
  
  protected void populateQueryParams() throws Exception {}
  
  protected void populateBodyParams() throws Exception {
    int instrSetDtlsLLRECSIZE = getArraySizefromReq(this.reqBodyParamsMap, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL");
    if (instrSetDtlsLLRECSIZE != 0) {
      instrSetDtlsLL[] instrSetDtlsLL = new instrSetDtlsLL[instrSetDtlsLLRECSIZE];
      for (int index = 0; index < instrSetDtlsLLRECSIZE; index++) {
        instrSetDtlsLL[index] = new instrSetDtlsLL();
        int instrGeneralDtlsLLRECSIZE = getArraySizefromReq(this.reqBodyParamsMap, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL");
        if (instrGeneralDtlsLLRECSIZE != 0) {
          instrGeneralDtlsLL[] instrGeneralDtlsLL = new instrGeneralDtlsLL[instrGeneralDtlsLLRECSIZE];
          for (int index1 = 0; index1 < instrGeneralDtlsLLRECSIZE; index1++) {
            instrGeneralDtlsLL[index1] = new instrGeneralDtlsLL();
            instrSetDtlsLL[index].setInstrGeneralDtlsLL(instrGeneralDtlsLL);
          } 
        } 
      } 
      this.reqObj.setInstrSetDtlsLL(instrSetDtlsLL);
    } 
    this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.CriteriaDtls.LocationId");
    if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.CriteriaDtls.LocationId", false))
      this.reqObj.getCriteriaDtls().setLocationId(getStringFieldData(this.data)); 
    this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.CriteriaDtls.dataEntryPrefFlag");
    if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.CriteriaDtls.dataEntryPrefFlag", true))
      this.reqObj.getCriteriaDtls().setDataEntryPrefFlag(getStringFieldData(this.data)); 
    this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.CriteriaDtls.reqExecDate");
    if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.CriteriaDtls.reqExecDate", false))
      this.reqObj.getCriteriaDtls().setReqExecDate(getCalendarFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.CriteriaDtls.reqExecDate")); 
    this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.CriteriaDtls.PaysysId");
    if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.CriteriaDtls.PaysysId", false))
      this.reqObj.getCriteriaDtls().setPaysysId(getStringFieldData(this.data)); 
    if (instrSetDtlsLLRECSIZE != 0)
      for (int index = 0; index < instrSetDtlsLLRECSIZE; index++) {
        this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtls.origReqExecDate");
        if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtls.origReqExecDate", false))
          this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtls().setOrigReqExecDate(getCalendarFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtls.origReqExecDate")); 
        int instrGeneralDtlsLLRECSIZE = getArraySizefromReq(this.reqBodyParamsMap, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL");
        if (instrGeneralDtlsLLRECSIZE != 0)
          for (int index1 = 0; index1 < instrGeneralDtlsLLRECSIZE; index1++) {
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.CrNetworkIdentifier");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.CrNetworkIdentifier", false))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getInstrGenDtls().setCrNetworkIdentifier(getStringFieldData(this.data)); 
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.creditorAcctId");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.creditorAcctId", true))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getInstrGenDtls().setCreditorAcctId(getStringFieldData(this.data)); 
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.debtorAcctId");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.debtorAcctId", false))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getInstrGenDtls().setDebtorAcctId(getStringFieldData(this.data)); 
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.DrNetworkIdentifier");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.DrNetworkIdentifier", false))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getInstrGenDtls().setDrNetworkIdentifier(getStringFieldData(this.data)); 
          }  
        if (instrGeneralDtlsLLRECSIZE != 0)
          for (int index1 = 0; index1 < instrGeneralDtlsLLRECSIZE; index1++) {
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].cfaDetails.endorsedInstr");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].cfaDetails.endorsedInstr", true))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getCfaDetails().setEndorsedInstr(getStringFieldData(this.data)); 
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].cfaDetails.emergencyCondition");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].cfaDetails.emergencyCondition", true))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getCfaDetails().setEmergencyCondition(getStringFieldData(this.data)); 
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].cfaDetails.doubtInCollectability");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].cfaDetails.doubtInCollectability", false))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getCfaDetails().setDoubtInCollectability(getStringFieldData(this.data)); 
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].cfaDetails.redepositedInstr");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].cfaDetails.redepositedInstr", true))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getCfaDetails().setRedepositedInstr(getStringFieldData(this.data)); 
          }  
        if (instrGeneralDtlsLLRECSIZE != 0)
          for (int index1 = 0; index1 < instrGeneralDtlsLLRECSIZE; index1++) {
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].creditCrncy");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].creditCrncy", false))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].setCreditCrncy(getStringFieldData(this.data)); 
          }  
        if (instrGeneralDtlsLLRECSIZE != 0)
          for (int index1 = 0; index1 < instrGeneralDtlsLLRECSIZE; index1++) {
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instructedAmt.currencyCode");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instructedAmt.currencyCode", false))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getInstrGenDtls().getPymtInstrDtls().getInstructedAmt().setCurrencyCode(getStringFieldData(this.data)); 
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instructedAmt.amountValue");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instructedAmt.amountValue", true))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getInstrGenDtls().getPymtInstrDtls().getInstructedAmt().setAmountValue(getDoubleFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instructedAmt.amountValue")); 
          }  
        if (instrGeneralDtlsLLRECSIZE != 0)
          for (int index1 = 0; index1 < instrGeneralDtlsLLRECSIZE; index1++) {
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].creditAmt.currencyCode");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].creditAmt.currencyCode", false))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getCreditAmt().setCurrencyCode(getStringFieldData(this.data)); 
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].creditAmt.amountValue");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].creditAmt.amountValue", false))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getCreditAmt().setAmountValue(getDoubleFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].creditAmt.amountValue")); 
          }  
        if (instrGeneralDtlsLLRECSIZE != 0)
          for (int index1 = 0; index1 < instrGeneralDtlsLLRECSIZE; index1++) {
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instructedCrncy");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instructedCrncy", true))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getInstrGenDtls().getPymtInstrDtls().setInstructedCrncy(getStringFieldData(this.data)); 
          }  
        if (instrGeneralDtlsLLRECSIZE != 0)
          for (int index1 = 0; index1 < instrGeneralDtlsLLRECSIZE; index1++) {
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instrmntDet.instrmntDate");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instrmntDet.instrmntDate", false))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getInstrGenDtls().getPymtInstrDtls().getInstrmntDet().setInstrmntDate(getCalendarFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instrmntDet.instrmntDate")); 
            this.data = (String)this.reqBodyParamsMap.get("AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instrmntDet.instrmntNum");
            if (isValidStringFieldData(this.data, "AddOutboundInstrEntryAndVerifyRq.instrSetDtlsLL[" + index + "].instrGeneralDtlsLL[" + index1 + "].instrGenDtls.pymtInstrDtls.instrmntDet.instrmntNum", true))
              this.reqObj.getInstrSetDtlsLL()[index].getInstrGeneralDtlsLL()[index1].getInstrGenDtls().getPymtInstrDtls().getInstrmntDet().setInstrmntNum(getStringFieldData(this.data)); 
          }  
      }  
  }
}
