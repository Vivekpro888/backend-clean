package mmm.demo.service;

import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import mmm.demo.domain.PaymentMethod;
import mmm.demo.model.PaymentOrder;
import mmm.demo.model.User;
import mmm.demo.response.PaymentResponse;

public interface PaymentService {

    PaymentOrder createOrder(User user, Long amount, PaymentMethod paymentMethod);

    PaymentOrder getPaymentOrderById(Long id) throws Exception;

    Boolean ProccedPaymentOrder (PaymentOrder paymentOrder,
                                 String paymentId) throws RazorpayException;

    PaymentResponse createRazorpayPaymentLink(User user,
                                              Long Amount,
                                              Long orderId) throws RazorpayException;

    PaymentResponse createStripePaymentLink(User user, Long Amount,
                                            Long orderId) throws StripeException;
}
