# 1. Config Server

# 2. Discovery Server ----> port: 8761

# 3. Customer Service ----> port: 8090

# 4. Product Service ----> port: 8050

# 5. Order Service (Kafka, Zookeeper) ----> port: 8070

# 6. Payment Service (Kafka, Zookeeper) ----> 8060

# 7. Notification Service (Email, Kafka) ----> 8040

## 🧠 Zookeeper nədir?

Apache Zookeeper — dağıtılmış sistemlər (distributed systems) üçün mərkəzi idarəetmə və koordinasiya xidmətidir.

- Yəni, sistemdə olan bir çox servis, instansiya və node-ların koordinasiyalı işləməsini təmin edir.

### 🔧 Zookeeper nə işə yarayır?

**Zookeeper aşağıdakı funksiyaları təmin edir:**

1. Service Discovery (Xidmət aşkarlanması)

- Zookeeper vasitəsilə sistemdə hansı servislərin işlədiyini bilmək mümkündür.

**📌 Məsələn:** Kafka brokerlərinin siyahısı Zookeeper-də qeyd olunur. Kafka producer/consumer bu siyahıdan istifadə
edərək
broker-lərlə əlaqə qurur.

2. Configuration Management (Konfiqurasiya idarəçiliyi)

- Zookeeper sistemin müxtəlif hissələrində istifadə olunan konfiqurasiyaları mərkəzləşdirilmiş şəkildə saxlayır və
  yeniləyə bilir.

**📌 Məsələn:** Hər hansı bir service-in portu, IP-si, vəziyyəti dəyişdikdə — bu məlumatlar Zookeeper üzərindən yenilənə
bilir.

3. Leader Election (Lider seçimi)

- Dağıtılmış sistemlərdə müəyyən qərarları vermək üçün bir lider seçmək vacibdir. Zookeeper bunu avtomatik həll edir.

**📌 Məsələn:** Kafka-da Partition-ların lider brokeri seçiləndə bu Zookeeper vasitəsilə olur.

4. Cluster Coordination (Klastır koordinasiyası)

- Bir neçə instansiyadan ibarət sistemlərdə, komponentlərin bir-biri ilə necə əlaqədə olduğunu koordinasiya edir.

📌 Məsələn: Kafka-da broker-lər arasında sinxronizasiya üçün istifadə olunur.

5. Metadata Storage (Metaməlumatların saxlanması)

- Zookeeper klasterin strukturuna, nodeların vəziyyətinə, xidmətlərin statusuna dair metadata saxlayır.

📌 Məsələn: Kafka-da hansı topic harada yerləşir — bu məlumatlar Zookeeper-də saxlanılır.

### 🎯 Zookeeper nə üçün istifadə olunur?

**Apache Zookeeper əsasən bu sistemlərdə istifadə olunur:**

| Sistem            | Zookeeper Rol                                                    |
|-------------------|------------------------------------------------------------------|
| **Apache Kafka**  | Broker-lərin idarəsi, topic-lərin və partition-ların metadata-sı |
| **Hadoop (HDFS)** | Namenode koordinasiyası                                          |
| **HBase**         | Master node və Region Server koordinasiyası                      |
| **Microservices** | Service discovery və konfiqurasiya paylanması                    |

### 📌 Kafka ilə Zookeeper

**Kafka 2.x və daha öncəki versiyalarda Zookeeper olmadan işləyə bilmirdi. Kafka-da aşağıdakı proseslər Zookeeper
üzərində baş verirdi:**

- Broker-lərin qeydiyyatı və monitorinqi
- Topic metadata-nın saxlanması
- Partition-ların liderlərinin seçimi

**🆕 Kafka 2.8+ versiyasında Zookeeper-siz (KRaft mode) işləyə bilir, amma hələ də çox sistemlərdə Zookeeper aktiv
şəkildə istifadə olunur.**

### 🧪 Sadə Məcaz (Misal ilə)

**Təsəvvür et ki, Zookeeper bir "nəzarətçi müəllimdir":**

- Sinifdə çoxlu şagird var (service-lər)
- Kim dərsdədir, kim yox, kim hansı mövzu ilə məşğuldur — hamısını Zookeeper izləyir
- Lider seçmək lazımdırsa — məsələn, sinif nümayəndəsi — onu da Zookeeper seçir
- Şagirdlər arasında gizli mesajlaşma və qarışıqlıq olmasın deyə koordinasiya yaradır

### ✅ Nəticə

- Apache Zookeeper — böyük sistemlərdəki komponentləri koordinasiya edən, konfiqurasiya və metadata idarə edən
  dağıtılmış idarəetmə sistemidir.

Bu sistem Kafka, Hadoop, HBase kimi texnologiyalar üçün vazkeçilməz arxitektur komponent olmuşdur.