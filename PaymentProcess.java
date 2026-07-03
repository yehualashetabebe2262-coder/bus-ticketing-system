 interface PaymentProcess {
    boolean teleBirrPayment(double amount , String telecomPhone) ;
     boolean mPesaPayment(double amount, String safariPhone);
     boolean bankPayment(double amount, String accountNumber);
}
