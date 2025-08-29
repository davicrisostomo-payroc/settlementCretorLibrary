package org.payroc.SettlementCreator.TSYS.D256.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import lombok.Data;

//[FixedLengthRecord()]
@Data
public class BatchTrailer {
      @FieldAlign(value = 7, padChar = '0')
      public Integer sequenceNumber;
      @FieldAlign(4)
      public final String transactionCode = TSYSConstants.TSYSTransactionCodes.BATCH_TRAILER;
      @FieldAlign(4)
      public String transmitBankNumber;
      @FieldAlign(5)
      public String batchFormatIndicator;
      @FieldAlign(3)
      public String julianDayOfYear;
      @FieldAlign(4)
      public String batchNumber;
      @FieldAlign(3)
      public String batchOperatorInitials;
      @FieldAlign(12)
      public String netAmountOfBatch;
      @FieldAlign(value = 6, padChar = '0')
      public Integer numberOfDebits;
      @FieldAlign(value = 10, padChar = '0')
      public long amountOfDebits;
      @FieldAlign(value = 6, padChar = '0')
      public Integer numberOfCredits;
      @FieldAlign(value = 10, padChar = '0')
      public long amountOfCredits;
      @FieldAlign(6)
      public String numberOfPayments;
      @FieldAlign(10)
      public String amountOfPayments;
      @FieldAlign(38)
      public String reserved1;
      @FieldAlign(15)
      public String expandedNetAmountOfBatch;
      @FieldAlign(15)
      public String expandedAmountOfDebits;
      @FieldAlign(15)
      public String expandedAmountOfCredits;
      @FieldAlign(15)
      public String expandedAmountOfPayments;
      @FieldAlign(68)
      public String reserved2;
    }
