package com.alipay.config;

import java.io.FileWriter;
import java.io.IOException;

/* *
 *类名：AlipayConfig
 *功能：基础配置类
 *详细：设置帐户有关信息及返回路径
 *修改日期：2017-04-05
 *说明：
 *以下代码只是为了方便商户测试而提供的样例代码，商户可以根据自己网站的需要，按照技术文档编写,并非一定要使用该代码。
 *该代码仅供学习和研究支付宝接口使用，只是提供一个参考。
 */

public class AlipayConfig {
	
//↓↓↓↓↓↓↓↓↓↓请在这里配置您的基本信息↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓

	// 应用ID,您的APPID，收款账号既是您的APPID对应支付宝账号
	public static String app_id = "9021000133601985";
	
	// 商户私钥，您的PKCS8格式RSA2私钥
    public static String merchant_private_key = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCKyn12ZODR542V7f6h7CtVXfaJYm/DlEhHB2tuckHYsdNcDTJYllvOmoaWwNRUDf1C2q8j0/pRsq1ptvuqxmbpKzOJ3ZHgA7Kii/KEnuiw8XhhJkwrImaBMtJsIkyDYUangQ6Yx1vq12WT+zn6vCTh3qzAp3/9BbujetNYG0wrU830Z4VfciSENgGc04PkhS63UspoDcqIWTIxNqoxZxe37qiDmfjuFiQoJULorFioYfDQ95QGZCGfidRw0E0boc5XuYp7lR/GGj05JNg79LeN5Xw+yZLuIVp20O6dO7v1maW7W9uC4y6MK6kcV0n8UzNQTYbH87J3DZdED+6y7R7PAgMBAAECggEABZdClpJZvBrnyTJdH4iz9ixi0gX1GpvOjY3u9fQEUwZWzU56yLbF2/y9jzUVWI13tkm45GiVnNTlx2xnlumHG71xxgv25F9BwuqASndcSERx5Pf1+YbZOjsh3tlC28f/YKACRoVBXqRuoxdrrn4FvlOKAfi9XyPr+xnniZUP7G7Umv+UqgjHs5jgCAgWkx1cxqPsmc6GxRj3TPZvHojVJujhNhgn3GKpWPPU6B9xzy7fby65UJe0AdC5IQDkh+wcoSWmNHnQQHj2KWN2OZ1tox1UEcvoU1S+/Yk2LUckJ+5ndddYxb/kW/RMBDdZhBLcdm0JLSCnK9XG6p+++xbHAQKBgQDDLsRTadPi2eN0xsWUFf6JzstMWbwAZ2Zj7sxHZSBYFekqplO5zpNje97ge+w6NpnTJojbnZdc04krDxtRIs5Bzi2X0nHAE9YkQ0EeJk411Rv6S7np7LG6C95AiT9mAbdXBaclkKxnCwxHODu2vhCQmBQeVnkD21n9U55nRWeoiQKBgQC2CX+LA9RkJmND07cv4lBaDCVuwsSLt3iV1HpH8L3blczZgNOh+s44kJ8HRxeXmIDhWGF793DIh0b4V20T8QGnLclLqrAabqhNe/AtLh7SWRTV0O4Yyd2PITs9vVxkAZlx+6PHS1yWQjj8N5AooeiYgo06drttyP3OpuBOhcmGlwKBgG8/drM8fIKuQlDLAs53As+1SHbKJrfsN5X6BAEliJvsUSv4BXzAW422isBUob5EZMTPD+5tElrcTzB1udIzDnC/fYktb5xVMhcVJkZy+t0ADKRLCTplqJ8sKI+MKtCPZdp55F0q6rkIuQTW7mIoTvS7Waw5CVzDZ7VWNdES5BRRAoGAWbyW7j2mDvTJjF8q9+T1vV4tectzvnhkbl//I8WuojfXcwVJzpjn3gSVEK5gF/Aq4GuEKutQ4tmlB7l5YRI2wWYVzEJJa85PE1tci7knooQdfEXxibDBktRL8uSNThNnxEPLeexRqRTeKJ9vZkhidAQvgLmVLcqeK6gh/TOAo+MCgYEAtxf338cZvP5dUNVuZyJmfyzR5M6rzxjalRYAkfNn/vxbjowJkdndzglU+LJBeeIYtvba/mWZWMoOh74crDRIWvUD/BpCS/6rICt2mOB9BZ8lcsxhfOJHYlnP7D9CjAQ8qVl/l3iL9K+jybgqbN3g2OzrOxHXfn3HUQpwvs9MOg0=";
	
	// 支付宝公钥,查看地址：https://openhome.alipay.com/platform/keyManage.htm 对应APPID下的支付宝公钥。
    public static String alipay_public_key = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAisp9dmTg0eeNle3+oewrVV32iWJvw5RIRwdrbnJB2LHTXA0yWJZbzpqGlsDUVA39QtqvI9P6UbKtabb7qsZm6Sszid2R4AOyoovyhJ7osPF4YSZMKyJmgTLSbCJMg2FGp4EOmMdb6tdlk/s5+rwk4d6swKd//QW7o3rTWBtMK1PN9GeFX3IkhDYBnNOD5IUut1LKaA3KiFkyMTaqMWcXt+6og5n47hYkKCVC6KxYqGHw0PeUBmQhn4nUcNBNG6HOV7mKe5Ufxho9OSTYO/S3jeV8PsmS7iFadtDunTu79Zmlu1vbguMujCupHFdJ/FMzUE2Gx/Oydw2XRA/usu0ezwIDAQAB";

	// 服务器异步通知页面路径  需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
	public static String notify_url = "http://localhost:8080/youguoyi/notify_url.jsp";

	// 页面跳转同步通知页面路径 需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
	public static String return_url = "http://localhost:8080/youguoyi/return_url.jsp";

	// 签名方式
	public static String sign_type = "RSA2";
	
	// 字符编码格式
	public static String charset = "utf-8";
	
	// 支付宝网关
	public static String gatewayUrl = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
	
	// 支付宝网关
	public static String log_path = "C:\\";


//↑↑↑↑↑↑↑↑↑↑请在这里配置您的基本信息↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑

    /** 
     * 写日志，方便测试（看网站需求，也可以改成把记录存入数据库）
     * @param sWord 要写入日志里的文本内容
     */
    public static void logResult(String sWord) {
        FileWriter writer = null;
        try {
            writer = new FileWriter(log_path + "alipay_log_" + System.currentTimeMillis()+".txt");
            writer.write(sWord);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

