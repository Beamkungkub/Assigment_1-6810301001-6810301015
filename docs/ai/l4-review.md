# Review of docs/ai/l4-testcases.md
Reviewers: Patiphanraksadi and Beamkungkub. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 22: `TC-14 \| isAllowed \| 1968-11-01, null \| false \| BV on start × RT1` | @return ของ isAllowed สัญญาเฉพาะกรณี true ร่างคาด false | แก้ contract แล้วเก็บ |
| 24 ถึง 27: `TC-16` ถึง `TC-19` (1968-11-01 กับ PG, PG-13, R, NC-17) | ซ้ำ partition มี rating (RT2) | ตัด |
| 34: `TC-26 \| isAllowed \| null, G \| NullPointerException \| DP3 with a rating present` | แม้มี rating ก็ต้อง throw NullPointerException ตาม @throws | เก็บ |
| ไม่มีในร่าง (ส่วนที่ 3 บรรทัด 58 ถึง 77) | ส่วนที่ 3 ไม่มีกรณี "ตั้งแต่ 1 พ.ย. 1968 และไม่มี rating" @return ของ isAllowed สัญญาเฉพาะกรณี true จึงเป็นกรณีที่ contract ไม่ตัดสิน | เพิ่ม |

Kept: TC-26 (null date with a rating) คาด NullPointerException ถูกต้อง เพราะ @throws ของ isAllowed ไม่ยกเว้นกรณีที่มี rating
Counts: แก้ 1 ตัด 1 เพิ่ม 1 เก็บ 1
Contract changed: @return ของ isAllowed (แก้จาก "true if" เป็น "true if and only if")
Note: ตรวจแล้ว 4 แถวข้างต้น แถวที่เหลือของร่างยังไม่ได้ตรวจ
