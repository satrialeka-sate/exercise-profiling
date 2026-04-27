## Create 2 other test plans for endpoints /all-student-name and /highest-gpa. 
### /all-student-name 
![Screenshot](assets/screenshot1.png)

### /highest-gpa
![Screenshot](assets/screenshot2.png)

## Run both test plans that you have previously created (for endpoint /highest-gpa and /all-student-name) via the command line

### /all-student-name 
![Screenshot](assets/screenshot3.png)

### /highest-gpa
![Screenshot](assets/screenshot4.png)

## CONCLUSION
Hasil uji JMeter menunjukkan bottleneck utama pada dua endpoint. Endpoint /all-student mengalami N+1 Query Problem, yaitu 1 query untuk mengambil semua student ditambah query terpisah untuk tiap student (total 101 query untuk 100 data), sehingga latency tinggi akibat banyak round trip ke database. Endpoint /highest-gpa tidak efisien karena melakukan full table scan ke memory lalu mencari nilai maksimum di Java, padahal database bisa melakukannya lebih cepat.

Optimasi dilakukan dengan JOIN FETCH untuk /all-student, mengurangi query dari 101 menjadi 1 dan meningkatkan performa hingga ~80–90%. Untuk /highest-gpa, logika dipindahkan ke database dengan ORDER BY gpa DESC LIMIT 1, mengurangi latency hingga ~70–85%. Endpoint /all-student-name juga dioptimalkan dengan mengganti += menjadi StringBuilder, sehingga mengurangi alokasi memory dan meningkatkan performa ~40–60%.

Secara keseluruhan, latency berhasil turun signifikan: /all-student ~80%, /highest-gpa ~80%, dan /all-student-name ~50%, dengan total pengurangan query hingga 98%. Optimasi ini efektif, mengurangi beban database, memory, dan CPU.

![Screenshot](assets/screenshot5.png)

## REFLECTION 

1. Perbedaan utama antara JMeter dan IntelliJ Profiler terletak pada fokus penggunaannya. JMeter digunakan untuk mengukur performa dari sisi eksternal aplikasi (black-box), seperti response time dan throughput saat diberi beban tertentu. Sedangkan IntelliJ Profiler digunakan untuk menganalisis performa dari dalam aplikasi (white-box), seperti penggunaan CPU, memory, serta method yang paling memakan waktu eksekusi.

2. Proses profiling sangat membantu dalam mengidentifikasi titik lemah pada aplikasi karena memberikan informasi detail terkait bagian code yang paling banyak menggunakan resource. Dengan demikian, kita dapat lebih mudah memahami penyebab bottleneck secara spesifik.

3. Menurut saya, IntelliJ Profiler cukup efektif dalam membantu analisis dan identifikasi bottleneck. Tools ini memberikan data yang jelas sehingga proses optimasi dapat dilakukan berdasarkan evidence, bukan sekadar asumsi.

4. Tantangan utama yang dihadapi biasanya adalah kompleksitas data hasil profiling yang cukup banyak dan terkadang sulit untuk diinterpretasikan. Selain itu, perbedaan environment juga dapat mempengaruhi hasil. Untuk mengatasinya, saya mencoba fokus pada bagian yang paling signifikan dan melakukan pengujian secara berulang untuk mendapatkan hasil yang lebih konsisten.

5. Manfaat utama dari penggunaan IntelliJ Profiler adalah kemampuan untuk mengetahui secara spesifik bagian code yang perlu dioptimasi. Hal ini membantu mengurangi trial and error karena proses perbaikan didasarkan pada data yang valid.

6. Jika terdapat perbedaan hasil antara profiling dengan IntelliJ Profiler dan pengujian menggunakan JMeter, saya akan melakukan pengecekan ulang terhadap skenario testing dan environment yang digunakan. Saya juga mempertimbangkan kedua hasil tersebut secara bersamaan untuk mendapatkan pemahaman yang lebih komprehensif.

7. Strategi optimasi yang saya lakukan biasanya berfokus pada efisiensi query database, perbaikan algoritma, serta pengelolaan memory. Setelah melakukan perubahan, saya akan melakukan pengujian ulang untuk memastikan adanya peningkatan performa tanpa mengganggu fungsionalitas aplikasi, misalnya melalui regression testing atau unit testing.