# simple-bank-panel

Java ile yazılmış, konsolda çalışan basit bir banka paneli. Gelişmeye açık bir öğrenme projesidir; gerçek bir bankacılık altyapısına bağlanmaz.

## Özellikler

Giriş yaptıktan sonra ana menüden şu işlemler seçilebilir:

1. **Hesap Makinesi:** toplama, çıkarma, çarpma ve bölme (sıfıra bölme kontrolü ile)
2. **Döviz Hesaplama:** TL tutarını kodda sabit tanımlı kurlarla Dolar, Euro ve gram altına çevirir
3. **Para Transferi:** alıcı ID, tutar ve açıklama alıp işlem özeti gösterir (gerçek transfer yapılmaz)
4. **Başvurular:** kredi kartı veya banka kartı başvurusu özeti
5. **QR İşlemler:** QR ile para çekme, yatırma ve ödeme senaryoları
6. **Çıkış**

## Çalıştırma

Java 14 veya üstü gerekir (`switch` ifadelerinde `->` kullanıldığı için).

```bash
java bank.java
```

Dosyadaki sınıfın adı `BankApplication` olduğu için `javac bank.java` hata verir; yukarıdaki tek dosya çalıştırma yöntemi derlemeye gerek kalmadan çalışır.

## Not

Giriş bilgileri demo amaçlı olarak `login()` metodunda sabit tanımlıdır. Bu alana gerçek bir şifre yazmayın.
