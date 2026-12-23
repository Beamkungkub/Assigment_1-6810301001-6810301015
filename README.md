# Rotten Potatoes (310-2205 วิศวกรรมซอฟต์แวร์ 2/2569)

![ci](https://github.com/Beamkungkub/Assigment_1-6810301001-6810301015/actions/workflows/ci.yml/badge.svg)

repository: https://github.com/Beamkungkub/Assigment_1-6810301001-6810301015

ทีม: `Assigment_1-6810301001-6810301015` สมาชิก: `Beamkungkub` และ `Patiphanraksadi`  
board ของทีม: https://teerawatkub.atlassian.net/jira/software/projects/A1/boards/36

ระบบแคตตาล็อกภาพยนตร์ Rotten Potatoes ที่ช่วยให้ผู้ปกครองและผู้ชมเลือกกรองหนังตามเรตติ้งที่ต้องการและเรียงดูหนังใหม่ได้สะดวก หลักฐานความต้องการจากลูกค้าอยู่ที่ `docs/intent/movie-filter.md` และบันทึกการยืนยันอยู่ที่ `docs/ai/l3-review.md`

## สรุปงาน (Summary)

| ช่วง | งานที่ทำ | หลักฐานใน repo |
|---|---|---|
| L1 | ตั้งค่าเครื่องมือ, Maven build, CI บน GitHub Actions | `.github/workflows/ci.yml`, `pom.xml` |
| L2 | โมเดลพื้นฐานของโปรเจกต์ Rotten Potatoes | `docs/L2.md` |
| L3 | เอกสาร intent, story card, Lo-Fi และ Cucumber scenario (`movie_filter`, `movie_sort`) | `docs/L3.md`, `docs/intent/movie-filter.md`, `docs/ai/l3-review.md`, `src/test/resources/features/` |
| L4 | โค้ดและบทฝึกตาม Lab L4 | `docs/L4.md` |
| Assignment #1 (A1) | เขียน `MovieCatalog.findByRating(Rating)` ตามสัญญา 5 ข้อ วิจารณ์ร่าง และทดลอง mutant | `docs/A1.md`, commit `28517eb`, `3a7e990`, `2cdcb15` |
| งานกลุ่มครั้งที่ 1 | อัปเดต `README.md`, จัดทำตาราง Story 6 เรื่อง, ตารางความเสี่ยงพร้อมแผน RMMM, อ้างอิง และจัดระเบียบหลักฐาน | ไฟล์นี้ และบอร์ด Jira ของทีม |

## ผลของ A1

* commit สัญญา 5 ข้อก่อนเขียนโค้ด (`28517eb`) และแยกร่างสำหรับวิจารณ์ไว้ที่ commit `3a7e990`
* เขียนเทสต์จากสัญญา 4 ข้อ แล้วรันบนร่างให้เห็นผลแดง 3 ข้อ
* พบข้อบกพร่องของร่าง 4 ข้อ ระบุบรรทัด ข้อสัญญา และเทสต์ที่จับได้ครบใน `docs/A1.md`
* ทดลองใส่ mutant โดยลบ `requireNonNull` แล้วเทสต์แดง 1 ข้อ
* แก้โค้ด `findByRating` ให้ตรงตามสัญญาทุกข้อ (เก็บแนวคิด `@see` จากร่างไว้ใน commit `2cdcb15`) พร้อมเทสต์กรณีหนังไม่มี rating และ reflection อธิบายสาเหตุที่เทสต์ของร่างเขียว

## หลักฐานตามเกณฑ์ (Evidence map)

| เกณฑ์ | หลักฐาน |
|---|---|
| 1 หลักฐานจากลูกค้าและ vision | `docs/intent/movie-filter.md`, บันทึกการยืนยันเมื่อ 25 พ.ย. ใน `docs/ai/l3-review.md` และบัตร story ใน `rp-stories.jpg` (อยู่ระหว่างเพิ่มไฟล์ vision และปรับ intent ให้ตรงคำตอบลูกค้า) |
| 2 story 6 เรื่อง ผ่าน SMART มี points และลำดับ | บอร์ด Jira ของทีม (ลิงก์ด้านบน) และตาราง Story 6 เรื่องด้านล่าง |
| 3 Lo-Fi storyboard อย่างน้อย 3 story | `rp-filter.jpg` และภาพ storyboard 2 ใบ (เพิ่มหนัง และดูรายละเอียดหนัง) |
| 4 feature อย่างน้อย 3 ไฟล์ มี happy และ sad รันใน CI | `movie_filter.feature`, `movie_sort.feature` ใน `src/test/resources/features/` (อยู่ระหว่างเพิ่มไฟล์ที่ 3 และตรวจสอบ CI บนแท็บ Actions) |
| 5 repository, CI badge, README, board, ตารางความเสี่ยง | CI badge ด้านบน, ไฟล์นี้, ลิงก์บอร์ด Jira และตารางความเสี่ยงพร้อมแผน RMMM ด้านล่าง |
| 6 สรุปงานและอ้างอิง 2 แหล่งขึ้นไป | หัวข้อสรุปงานและอ้างอิงด้านล่างในไฟล์นี้ |

## Story ของทีม (6 เรื่อง)

| ลำดับ | Story | บทบาท | points | priority | หมายเหตุ/ที่มา |
|---|---|---|---|---|---|
| 1 | As a concerned parent, I want to filter movies by rating so that I can quickly pick family-appropriate movies. | concerned parent | 3 | High | จากบัตร `rp-stories.jpg` และ `docs/intent/movie-filter.md` |
| 2 | As a moviegoer, I want to sort movies newest first so that I can find recent releases easily. | moviegoer | 2 | High | จากบัตร `rp-stories.jpg` และ `movie_sort.feature` |
| 3 | As a moviegoer, I want to add a new movie to the catalog so that the list stays up to date. | moviegoer | 2 | Medium | เชื่อมกับภาพ storyboard เพิ่มหนัง |
| 4 | As a moviegoer, I want to view movie details so that I can check information before watching. | moviegoer | 2 | Medium | เชื่อมกับภาพ storyboard ดูรายละเอียดหนัง |
| 5 | As a moviegoer, I want to search movies by title so that I can find a specific movie quickly. | moviegoer | 2 | Medium | ร่างเพิ่มเติมให้ครบ 6 story (รอ customer proxy ยืนยัน) |
| 6 | As a moviegoer, I want to see all movies in the catalog so that I can browse without applying a filter. | moviegoer | 1 | Low | ร่างเพิ่มเติมให้ครบ 6 story (รอ customer proxy ยืนยัน) |

รวมขนาดงาน 12 points (ทุกเรื่องไม่เกิน 5 points เพื่อให้ง่ายต่อการส่งมอบและประเมินใหม่ร่วมกับ customer proxy)

## ตารางความเสี่ยง (Risk table)

`exposure = โอกาส × ผลกระทบ` (ผลกระทบ: 1 เล็กน้อย, 2 พอรับได้, 3 ร้ายแรง, 4 หายนะ) เรียงจากมากไปน้อย ความเสี่ยงที่อยู่เหนือเส้นตัด (`exposure >= 0.9`) มีแผน RMMM กำกับ

| # | ความเสี่ยง | โอกาส | ผลกระทบ | exposure |
|---|---|---|---|---|
| 1 | รับร่างโค้ด/เทสต์/story จาก AI โดยไม่อ่านและไม่ตรวจสอบ | 50% | 3 | 1.5 |
| 2 | ทำงานคนละเครื่อง ลืม pull/push หรือชื่อ author/committer ไม่ตรงกติกา | 50% | 2 | 1.0 |
| 3 | สมาชิกคนใดคนหนึ่งไม่ว่างใกล้วันส่ง (ทีมมี 2 คน) | 30% | 3 | 0.9 |
| 4 | เปิดเผยการใช้ AI ใน `docs/AI_LOG.md` หรือ commit trailer ไม่ครบ | 30% | 3 | 0.9 |
| - | **เส้นตัด (cut-off): ด้านล่างยอมรับความเสี่ยงและเฝ้าดู** | | | |
| 5 | Story ไม่ผ่าน SMART หรือใหญ่เกิน 5 points | 40% | 2 | 0.8 |
| 6 | ไฟล์ `.feature` ขาด sad path หรือ CI แดงหลังแก้ไข | 30% | 2 | 0.6 |
| 7 | build พังเพราะ JDK หรือ Maven ไม่ตรงเวอร์ชัน (ต้องใช้ JDK 25) | 20% | 3 | 0.6 |
| 8 | Checkstyle แจ้งเตือนจำนวนมากจากโค้ดฐาน | 20% | 1 | 0.2 |

### แผน RMMM ของความเสี่ยงเหนือเส้นตัด

| # | Mitigation (ลดโอกาส) | Monitoring (เฝ้าดู) | Management (ถ้าเกิดขึ้น) |
|---|---|---|---|
| 1 | เขียนเทสต์จากสัญญาก่อน ตรวจทุกบรรทัด และทดลอง mutant ก่อน merge | ให้สมาชิกอีกคนตรวจ diff ใน Pull Request ก่อน approve | revert commit ที่ไม่ผ่านเกณฑ์ แก้ใหม่เอง และบันทึกใน `docs/AI_LOG.md` |
| 2 | รัน `git pull` ก่อนเริ่มงาน เช็ก `git config user.name`/`user.email` ให้ตรงบัญชีตัวเอง และ push ทุกครั้งหลังจบงาน | ตรวจประวัติ commit (`git log`) และแท็บ Pull requests ก่อนรวมเข้า `main` | แก้ conflict บน branch ตัวเอง (หลีกเลี่ยง `--force`) และระบุเครดิตผู้ทำงานร่วมให้ชัด |
| 3 | แบ่งงานชัดเจนบนบอร์ด Jira อัปเดตสถานะตามจริงและไม่ดองงานไว้ใกล้วันส่ง | ตรวจบอร์ดและแท็บ PR ทุกสัปดาห์ก่อนส่งงาน | สมาชิกอีกคนรับงานที่ค้างต่อจากรายการบนบอร์ดและเอกสารใน repo |
| 4 | บันทึกแถวใหม่ใน `docs/AI_LOG.md` และใส่ trailer `AI-assisted:` ทันทีที่ใช้ AI ช่วยงาน | ตรวจ `docs/AI_LOG.md` เทียบกับ `git log --format="%(trailers)"` ก่อนส่งทุกครั้ง | เพิ่มแถวที่ตกหล่นย้อนหลังพร้อมระบุวันที่และผู้ตรวจสอบตามจริง |

## วิธี build

ต้องใช้ JDK 25 (ตรวจสอบด้วย `java -version`)

```bash
./mvnw -B verify      # macOS / Linux
mvnw.cmd -B verify    # Windows
