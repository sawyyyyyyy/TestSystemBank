import static org.junit.Assert.*;
import org.junit.Test;

public class BankTest {

    Bank bank = new Bank();

    @Test
    public void testValidWithdrawal() {
        // اختبار سحب ناجح
        assertEquals("Success: Withdrawal completed", bank.bankWithdrawal(100, 150));
    }

    @Test
    public void testOverLimitWithdrawal() {
        // اختبار سحب مبلغ أكبر من الرصيد
        assertEquals("Error: Insufficient balance", bank.bankWithdrawal(100, 150));
    }

    @Test
    public void testNegativeAmount() {
        // اختبار سحب مبلغ غير صالح (سالب أو صفر)
        assertEquals("Error: Invalid amount", bank.bankWithdrawal(100, -10));
    }
}
