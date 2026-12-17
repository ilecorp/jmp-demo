package ru.ilecorp.jmp.schema.notification;

import java.util.List;

import ru.ilecorp.jmp.core.admin.JNotification;
import ru.ilecorp.jmp.core.annotation.JModelPart;
import ru.ilecorp.jmp.core.domain.JContext;
import ru.ilecorp.jmp.core.schema.select.SelectNavigatorTop;

@JModelPart
public class MailTest extends JNotification<SelectNavigatorTop> {
  public final static MailTest INSTANCE = new MailTest();

  @Override
  protected String resolveSubject(JContext ctx, SelectNavigatorTop object) {
    return "Тестовое уведомление для %s".formatted(object.getCode());
  }

  @Override
  protected List<String> resolveTo(JContext ctx, SelectNavigatorTop object) {
    return List.of("demo@jmatrixplatrform.ru");
  }

  @Override
  protected List<String> resolveCc(JContext ctx, SelectNavigatorTop object) {
    return List.of();
  }

  @Override
  protected List<String> resolveBcc(JContext ctx, SelectNavigatorTop object) {
    return List.of();
  }

  @Override
  protected String resolveBody(JContext ctx, SelectNavigatorTop object) {
    return """
        <!DOCTYPE html>
        <html>
        <head>
            <meta charset="UTF-8">
            <title>Тестовое уведомление</title>
        </head>
        <body style="margin: 0; padding: 0; font-family: Arial, sans-serif; background-color: #f4f4f4;">
            <table width="100%" border="0" cellspacing="0" cellpadding="0" style="background-color: #f4f4f4; padding: 20px;">
                <tr>
                    <td align="center">
                        <table width="600" border="0" cellspacing="0" cellpadding="0" style="background-color: #ffffff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
                            <!-- Шапка -->
                            <tr>
                                <td style="background-color: #4A90E2; padding: 20px; text-align: center; color: #ffffff;">
                                    <h1 style="margin: 0; font-size: 24px;">Привет от Spring Boot!</h1>
                                </td>
                            </tr>
                            <!-- Контент -->
                            <tr>
                                <td style="padding: 40px; color: #333333; line-height: 1.6;">
                                    <p style="font-size: 18px; margin-top: 0;">Здравствуйте!</p>
                                    <p>Это тестовое письмо, отправленное через <strong>JavaMailSender</strong>.</p>
                                    <p>Если вы видите это сообщение, значит настройки SMTP и HTML-верстка работают корректно.</p>

                                    <div style="text-align: center; margin-top: 30px;">
                                        <a href="https://spring.io" style="background-color: #4CAF50; color: white; padding: 12px 25px; text-decoration: none; border-radius: 5px; font-weight: bold; display: inline-block;">Перейти на сайт</a>
                                    </div>
                                </td>
                            </tr>
                            <!-- Футер -->
                            <tr>
                                <td style="background-color: #f9f9f9; padding: 20px; text-align: center; color: #777777; font-size: 12px;">
                                    <p style="margin: 0;">Вы получили это письмо, потому что запущено тестирование уведомлений.</p>
                                    <p style="margin: 5px 0 0;">&copy; 2024 Ваше Приложение</p>
                                </td>
                            </tr>
                        </table>
                    </td>
                </tr>
            </table>
        </body>
        </html>
                """;
  }

}
