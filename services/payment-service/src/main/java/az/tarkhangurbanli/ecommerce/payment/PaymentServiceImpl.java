package az.tarkhangurbanli.ecommerce.payment;

import az.tarkhangurbanli.ecommerce.notification.NotificationProducer;
import az.tarkhangurbanli.ecommerce.notification.PaymentNotificationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repository;
    private final NotificationProducer notificationProducer;

    @Transactional
    @Override
    public Long createPayment(PaymentRequest request) {
        var payment = repository.save(
                new Payment(
                        null,
                        request.amount(),
                        request.paymentMethod(),
                        request.orderId(),
                        null,
                        null
                )
        );

        notificationProducer.sendNotification(
                new PaymentNotificationRequest(
                        request.orderReference(),
                        request.amount(),
                        request.paymentMethod(),
                        request.customer().firstname(),
                        request.customer().lastname(),
                        request.customer().email()
                )
        );

        return payment.getId();
    }
}
