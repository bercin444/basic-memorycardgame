# Easy Memory Card Game

Bu proje Java Swing kullanılarak geliştirilmiş basit bir hafıza kartı oyunudur.

## Projenin Amacı

Oyuncu, kapalı kartları çevirerek aynı olan kart çiftlerini bulmaya çalışır. Oyun sonunda oyuncunun skoru hesaplanır ve skor tablosuna kaydedilir.

## Kullanılan Teknolojiler

- Java
- Java Swing
- Dosya işlemleri
- ArrayList
- Nesne yönelimli programlama

## Özellikler

- Oyuncu adı ile giriş yapma
- Kartların kapalı şekilde `?` olarak görünmesi
- Kart eşleştirme sistemi
- Yanlış hamle sayısı
- Skor hesaplama
- Skorları dosyaya kaydetme
- Aynı oyuncu tekrar oynarsa yüksek skoru tutma
- Skor tablosunda puana göre sıralama

## Paket Yapısı

- `gui`: Ekran tasarımlarını içerir.
  - `LoginScreen`
  - `GameScreen`
  - `ScoreScreen`

- `easymemorycard.logic`: Oyun mantığı ve skor işlemlerini içerir.
  - `GameManager`
  - `ScoreManager`
  - `Card`

- `model`: Oyuncu bilgilerini içerir.
  - `Player`

## Nasıl Çalıştırılır?

Program `Easymemorycard.java` dosyasındaki `main` metodu ile başlatılır.

Çalışma akışı:

```text
LoginScreen → GameScreen → ScoreScreen
