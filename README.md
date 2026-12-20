# Лаборатори 16. Кино театрын тасалбарын үнэ

**О.Шинэбаяр** · **b232270023** · F.CSA313

[Java болон Maven-ийн хувилбар](results/versions.txt)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: C:\Users\User\OneDrive - Mongolian University of Science and Technology\Documents\ChatGPT\shyne\apache-maven-3.9.9
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: C:\Users\User\OneDrive - Mongolian University of Science and Technology\Documents\ChatGPT\shyne\tools\jdk-17.0.21.1+2
Default locale: en_US, platform encoding: Cp1252
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## Үр дүн

Анхны [8 тест](results/mvn-verify-start.txt) бүгд тэнцсэн ч [35 шинэ тохиолдол](test-design.md) үнийн гурван алдааг илрүүлэв. [PR #1](https://github.com/B232270023/lab16/pull/1) дээр [эхний CI унаж](https://github.com/B232270023/lab16/actions/runs/50617179338), зөвхөн үнийн кодын гурван мөрийг зассаны дараа [CI тэнцсэн](https://github.com/B232270023/lab16/actions/runs/50617260840). [Засварын дараах 43 тест](results/mvn-verify-fixed.txt) бүгд тэнцэв. JaCoCo-ийн тайланд мөрийн хамралт 18/18 хэвээр, салааны хамралт [15/16](results/jacoco-start.csv)-аас [16/16](results/jacoco-fixed.csv) болов.

## Илэрсэн алдаанууд

[Тестийн загвар](test-design.md) дахь 35 тохиолдлыг эхний 8 тесттэй хамт ажиллуулахад [43-аас 8 нь унасан](results/mvn-test-red.txt). Доорх мөрийн дугаар нь [эхний хувилбарын код](https://github.com/B232270023/lab16/blob/a179191f98417aeefebac9f02ba3fb79bfea5687/src/main/java/mn/edu/must/sqat/TicketPricing.java)-ыг заана.

| № | Мөр ба нөхцөл | Дүрэм | Тест ба алдааны гаралт | Төрөл |
|---|---|---|---|---|
| 1 | 36, `age <= 6` | 6 наснаас хүүхдийн үнэ 5000₮ | T6, `basePriceAtBoundaries` — `expected: <5000> but was: <0>` | Зааг |
| 2 | 42, `age > 65` | 65 наснаас ахмадын үнэ 4000₮ | T14, `basePriceAtBoundaries` — `expected: <4000> but was: <10000>` | Зааг |
| 3 | 55, `price / 20` | Амралтын өдөр 20% нэмнэ | T27, `finalPriceByDayAndGroup` — `expected: <12000> but was: <10500>` | Буруу хуваагч |

Гурав дахь алдаа T27–T30, T32, T33 гэсэн зургаан тохиолдолд илэрсэн. Тухайлбал T29 дээр 10500₮-өөс 15% хасахад 8925₮ гарсан. Зөв суурь нь нэмэгдэлтэй 12000₮ учраас хөнгөлсний дараа 10200₮ төлнө.

## PIT хэмжилт

| Үе | Үүссэн | Илрүүлсэн | Амьд үлдсэн | Mutation score |
|---|---:|---:|---:|---:|
| [Анхны 8 тест](results/pit-start.txt) | 31 | 23 | 8 | 74% |
| [PR #2-ын өмнө](results/pit-before.txt) | 31 | 31 | 0 | 100% |
| [PR #2-ын дараа](results/pit-after.txt) | 31 | 31 | 0 | 100% |

[Заагийн тестүүд](src/test/java/mn/edu/must/sqat/TicketPricingSpecTest.java) эхний PR дээр бүх мутантыг илрүүлсэн. Жишээ нь `age <= 17` нөхцөлийг `age < 17` болговол T9-д 17 настай хүүхдийн үнэ 10000₮ болно. Бүлгийн босгыг `> 10` болговол T25-д 8500₮ хүлээхэд 10000₮ гарна. Нэмэгдлийн хуваах үйлдлийг үржихээр солиход анхны шалгалт үнийн өсөлтийг зөвшөөрөх боловч яг 12000₮ шаарддаг T27 унадаг.

Хоёр дахь PR эхлэхэд амьд мутант үлдээгүй тул [нэмэлт хоёр тестээр](src/test/java/mn/edu/must/sqat/TicketPricingPropertyTest.java) бүх 121 насыг шалгав. Ганцаар үзэхэд амралтын өдрийн үнийг 5-аар үржүүлсэн нь энгийн өдрийн үнийг 6-аар үржүүлсэнтэй тэнцэнэ. Хоёр төрлийн өдөрт 10 хүний тариф нь 9 хүний тарифын 85% бөгөөд бүлэг `Integer.MAX_VALUE` хүртэл томроход дахин хөнгөлөхгүй. Үнэгүй тасалбарт ч эдгээр тэнцэтгэл биелнэ. [Эцсийн 45 тест](results/mvn-verify-final.txt) бүгд тэнцсэн.

## Ажиллуулах

```sh
mvn -B clean verify
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage
```

Эхний команд Checkstyle, JUnit болон JaCoCo-ийн 80%-ийн босгыг шалгана. Дараагийн командын дэлгэрэнгүй тайлан `target/pit-reports/index.html` дотор үүснэ. [Шууд push татгалзсан гаралт](results/direct-push-rejected.txt) болон [кодын шалгалт](https://github.com/B232270023/lab16/pull/1#pullrequestreview-6429820254) нь өөрчлөлт хянасан явцыг харуулна.

## Дүгнэлт

EP аргаар насны дөрвөн тариф болон хоёр хүчингүй мужийг ялгав. BVA аргаар 5 ба 6, 64 ба 65 насыг хослуулан шалгахад тариф шилжих хоёр зааг буруу байв. Анхны тестүүд 3, 12, 30, 70 насыг сонгосон учраас эдгээр зөрүү илрээгүй. Амралтын өдрийн анхны тестэд 5 хувийн өсөлт ч хангалттай байжээ. Яг 12000₮ хүлээсэн шалгалт нэмэгдлийн алдааг илрүүлэв.

Мөрийн хамралт 100% байсан ч эхний тестүүд найман мутантыг өнгөрөөсөн. PIT нь нөхцөл эсвэл тооцоог өөрчлөхөд тестүүд ялгааг мэдэрч байгаа эсэхийг хэмжсэн. Хүлээгдэх утгыг дүрмээс тооцсон нь нэг шалтгаанаас үүссэн зургаан зөрүүг хамтад нь тайлбарлахад туслав. Бодит төсөлд тариф өөрчлөгдөх бүрд эхлээд заагийн жишээг шинэчилж, дараа нь засварыг CI дээр шалгах боломжтой.

Тестийн загвар, код, тайлан, review-г боловсруулахад AI туслах ашигласан.
