# 📘 Modul Spring Boot Dasar

Dokumentasi ini berisi penjelasan konsep fundamental dalam Spring Boot yang menjadi pondasi pengembangan aplikasi.

---

## 🔹 Inversion of Control (IoC)
- Prinsip di mana kontrol pembuatan dan pengelolaan objek dialihkan dari developer ke framework.
- Membantu mengurangi ketergantungan (*coupling*) antar komponen.
- Spring Container bertanggung jawab atas instansiasi dan manajemen objek.

---

## 🔹 Application Context
- Merupakan implementasi dari IoC Container di Spring.
- Menyediakan konfigurasi dan manajemen *bean*.
- Mendukung fitur seperti *internationalization*, *event propagation*, dan akses ke environment.

---

## 🔹 Dependency Injection (DI)
- Proses memasukkan dependensi ke dalam objek secara otomatis oleh Spring.
- Menghindari penggunaan `new` untuk membuat objek secara manual.
- Bentuk umum:
    - Constructor Injection
    - Setter Injection
    - Field Injection

---

## 🔹 Bean
- Objek yang dikelola oleh Spring Container.
- Didefinisikan melalui anotasi (`@Component`, `@Service`, `@Repository`, `@Controller`) atau konfigurasi dengan `@Bean`.
- Bean memiliki siklus hidup yang diatur oleh Spring.

---

## 🔹 Life Cycle
- Tahapan siklus hidup *bean*:
    1. Instansiasi
    2. Dependency Injection
    3. Inisialisasi (`@PostConstruct`)
    4. Siap digunakan
    5. Destroy (`@PreDestroy`)
- Spring mengatur seluruh proses ini secara otomatis.

---

## 🔹 Event Listener
- Mekanisme untuk mendengarkan event dalam Application Context.
- Contoh event: `ContextRefreshedEvent`, `ContextClosedEvent`.
- Digunakan untuk menjalankan logika tertentu saat event terjadi.

---

## 📌 Ringkasan
- **IoC** → Framework mengelola objek.
- **ApplicationContext** → Container utama Spring.
- **DI** → Dependensi disuntikkan otomatis.
- **Bean** → Objek yang dikelola Spring.
- **Life Cycle** → Tahapan hidup bean dari awal hingga destroy.
- **Event Listener** → Menangani event dalam konteks aplikasi.

---
