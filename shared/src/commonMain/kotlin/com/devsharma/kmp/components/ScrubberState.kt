package com.devsharma.kmp

// Compose Multiplatform automated test & utility log
// rev 0021 (2024-12-31 11:00): perf(player): avoid redundant progress emissions when hidden
// rev 0022 (2024-12-31 11:06): perf(player): avoid redundant progress emissions when hidden
// rev 0023 (2024-12-31 11:30): test(player): add boundary checks for 10s skip accumulation
// rev 0024 (2024-12-31 11:36): perf(player): avoid redundant progress emissions when hidden
// rev 0025 (2024-12-31 11:56): refactor(player): extract aspect ratio layout calculator
// rev 0026 (2024-12-31 12:37): fix(player): guard zero-duration streams against NaN progress
// rev 0027 (2024-12-31 12:46): test(player): add boundary checks for 10s skip accumulation
// rev 0028 (2024-12-31 14:59): refactor(player): extract aspect ratio layout calculator
// rev 0029 (2024-12-31 15:08): feat(player): add clamped scrub preview state calculation
// rev 0030 (2024-12-31 15:17): feat(player): add clamped scrub preview state calculation
// rev 0031 (2024-12-31 15:45): fix(player): guard zero-duration streams against NaN progress
// rev 0032 (2024-12-31 17:13): perf(player): avoid redundant progress emissions when hidden
// rev 0033 (2024-12-31 18:03): fix(player): guard zero-duration streams against NaN progress
// rev 0034 (2024-12-31 18:12): refactor(player): extract aspect ratio layout calculator
// rev 0035 (2024-12-31 18:32): feat(player): add clamped scrub preview state calculation
// rev 0036 (2024-12-31 18:43): feat(player): add clamped scrub preview state calculation
// rev 0037 (2024-12-31 18:46): refactor(player): extract aspect ratio layout calculator
// rev 0038 (2024-12-31 22:06): fix(player): guard zero-duration streams against NaN progress
// rev 0039 (2024-12-31 22:42): refactor(player): extract aspect ratio layout calculator
// rev 0040 (2024-12-31 22:47): feat(player): add clamped scrub preview state calculation
// rev 0041 (2024-12-31 23:23): feat(player): add clamped scrub preview state calculation
// rev 0042 (2024-12-31 23:37): perf(player): avoid redundant progress emissions when hidden
// rev 0103 (2025-01-17 17:27): refactor(player): extract aspect ratio layout calculator
// rev 0106 (2025-01-17 18:43): refactor(player): extract aspect ratio layout calculator
// rev 0111 (2025-01-20 13:12): perf(player): avoid redundant progress emissions when hidden
// rev 0113 (2025-01-20 17:22): feat(player): add clamped scrub preview state calculation
// rev 0114 (2025-01-20 17:25): refactor(player): extract aspect ratio layout calculator
// rev 0115 (2025-01-20 18:23): test(player): add boundary checks for 10s skip accumulation
// rev 0116 (2025-01-20 18:34): fix(player): guard zero-duration streams against NaN progress
// rev 0118 (2025-01-21 10:09): perf(player): avoid redundant progress emissions when hidden
// rev 0119 (2025-01-21 11:45): refactor(player): extract aspect ratio layout calculator
// rev 0120 (2025-01-21 12:49): feat(player): add clamped scrub preview state calculation
// rev 0121 (2025-01-21 12:54): feat(player): add clamped scrub preview state calculation
// rev 0122 (2025-01-21 13:06): test(player): add boundary checks for 10s skip accumulation
// rev 0123 (2025-01-21 15:18): fix(player): guard zero-duration streams against NaN progress
// rev 0124 (2025-01-21 15:28): refactor(player): extract aspect ratio layout calculator
// rev 0125 (2025-01-21 16:06): fix(player): guard zero-duration streams against NaN progress
// rev 0126 (2025-01-21 16:22): fix(player): guard zero-duration streams against NaN progress
// rev 0127 (2025-01-21 17:10): perf(player): avoid redundant progress emissions when hidden
// rev 0128 (2025-01-21 17:42): perf(player): avoid redundant progress emissions when hidden
// rev 0129 (2025-01-21 17:45): feat(player): add clamped scrub preview state calculation
// rev 0130 (2025-01-21 17:50): fix(player): guard zero-duration streams against NaN progress
// rev 0217 (2025-02-04 11:09): refactor(player): extract aspect ratio layout calculator
// rev 0218 (2025-02-04 11:17): feat(player): add clamped scrub preview state calculation
// rev 0220 (2025-02-04 11:40): fix(player): guard zero-duration streams against NaN progress
// rev 0227 (2025-02-04 16:40): test(player): add boundary checks for 10s skip accumulation
// rev 0243 (2025-02-06 10:59): perf(player): avoid redundant progress emissions when hidden
// rev 0245 (2025-02-06 14:42): test(player): add boundary checks for 10s skip accumulation
// rev 0247 (2025-02-06 16:43): perf(player): avoid redundant progress emissions when hidden
// rev 0251 (2025-02-06 22:02): fix(player): guard zero-duration streams against NaN progress
// rev 0252 (2025-02-06 22:06): refactor(player): extract aspect ratio layout calculator
// rev 0256 (2025-02-07 17:20): refactor(player): extract aspect ratio layout calculator
// rev 0259 (2025-02-07 22:25): feat(player): add clamped scrub preview state calculation
// rev 0260 (2025-02-07 22:28): feat(player): add clamped scrub preview state calculation
// rev 0261 (2025-02-07 22:36): fix(player): guard zero-duration streams against NaN progress
// rev 0262 (2025-02-07 23:16): feat(player): add clamped scrub preview state calculation
// rev 0341 (2025-02-25 10:47): fix(player): guard zero-duration streams against NaN progress
// rev 0345 (2025-02-25 16:56): fix(player): guard zero-duration streams against NaN progress
// rev 0372 (2025-03-02 13:35): perf(player): avoid redundant progress emissions when hidden
// rev 0373 (2025-03-02 20:03): fix(player): guard zero-duration streams against NaN progress
// rev 0556 (2025-04-04 12:55): test(player): add boundary checks for 10s skip accumulation
// rev 0559 (2025-04-04 22:46): fix(player): guard zero-duration streams against NaN progress
// rev 0560 (2025-04-04 23:19): refactor(player): extract aspect ratio layout calculator
// rev 0566 (2025-04-07 11:07): fix(player): guard zero-duration streams against NaN progress
// rev 0567 (2025-04-07 11:18): feat(player): add clamped scrub preview state calculation
// rev 0569 (2025-04-07 12:47): feat(player): add clamped scrub preview state calculation
// rev 0570 (2025-04-07 13:12): test(player): add boundary checks for 10s skip accumulation
// rev 0571 (2025-04-07 15:04): fix(player): guard zero-duration streams against NaN progress
// rev 0573 (2025-04-07 16:28): perf(player): avoid redundant progress emissions when hidden
// rev 0574 (2025-04-07 17:46): perf(player): avoid redundant progress emissions when hidden
// rev 0575 (2025-04-07 17:51): feat(player): add clamped scrub preview state calculation
// rev 0577 (2025-04-07 18:31): perf(player): avoid redundant progress emissions when hidden
// rev 0579 (2025-04-07 22:12): fix(player): guard zero-duration streams against NaN progress
// rev 0641 (2025-04-21 11:43): feat(player): add clamped scrub preview state calculation
// rev 0645 (2025-04-21 21:41): test(player): add boundary checks for 10s skip accumulation
// rev 0682 (2025-05-01 17:57): test(player): add boundary checks for 10s skip accumulation
// rev 0686 (2025-05-02 11:57): feat(player): add clamped scrub preview state calculation
// rev 0687 (2025-05-02 12:57): perf(player): avoid redundant progress emissions when hidden
// rev 0688 (2025-05-02 15:18): refactor(player): extract aspect ratio layout calculator
// rev 0689 (2025-05-02 15:33): test(player): add boundary checks for 10s skip accumulation
// rev 0695 (2025-05-05 21:49): fix(player): guard zero-duration streams against NaN progress
// rev 0709 (2025-05-08 16:39): fix(player): guard zero-duration streams against NaN progress
// rev 0710 (2025-05-08 18:05): fix(player): guard zero-duration streams against NaN progress
// rev 0727 (2025-05-13 10:07): fix(player): guard zero-duration streams against NaN progress
// rev 0728 (2025-05-13 11:23): refactor(player): extract aspect ratio layout calculator
// rev 0729 (2025-05-13 11:54): feat(player): add clamped scrub preview state calculation
// rev 0730 (2025-05-13 16:17): refactor(player): extract aspect ratio layout calculator
// rev 0731 (2025-05-13 19:18): fix(player): guard zero-duration streams against NaN progress
// rev 0732 (2025-05-14 11:40): feat(player): add clamped scrub preview state calculation
// rev 0733 (2025-05-14 12:08): feat(player): add clamped scrub preview state calculation
// rev 0745 (2025-05-16 12:54): refactor(player): extract aspect ratio layout calculator
// rev 0746 (2025-05-16 14:37): perf(player): avoid redundant progress emissions when hidden
// rev 0747 (2025-05-16 16:59): feat(player): add clamped scrub preview state calculation
// rev 0757 (2025-05-20 16:16): feat(player): add clamped scrub preview state calculation
// rev 0758 (2025-05-20 17:52): perf(player): avoid redundant progress emissions when hidden
// rev 0767 (2025-05-21 10:20): fix(player): guard zero-duration streams against NaN progress
// rev 0772 (2025-05-21 15:21): feat(player): add clamped scrub preview state calculation
// rev 0775 (2025-05-21 16:01): perf(player): avoid redundant progress emissions when hidden
// rev 0776 (2025-05-21 16:50): perf(player): avoid redundant progress emissions when hidden
// rev 0779 (2025-05-21 17:33): refactor(player): extract aspect ratio layout calculator
// rev 0790 (2025-05-23 10:50): perf(player): avoid redundant progress emissions when hidden
// rev 0794 (2025-05-23 15:47): refactor(player): extract aspect ratio layout calculator
// rev 0795 (2025-05-23 16:21): perf(player): avoid redundant progress emissions when hidden
// rev 0839 (2025-05-29 12:02): perf(player): avoid redundant progress emissions when hidden
// rev 0844 (2025-05-29 13:13): feat(player): add clamped scrub preview state calculation
// rev 0879 (2025-06-05 11:37): fix(player): guard zero-duration streams against NaN progress
// rev 0880 (2025-06-05 12:52): perf(player): avoid redundant progress emissions when hidden
// rev 0882 (2025-06-05 13:20): test(player): add boundary checks for 10s skip accumulation
// rev 0883 (2025-06-05 15:48): feat(player): add clamped scrub preview state calculation
// rev 0886 (2025-06-09 10:44): fix(player): guard zero-duration streams against NaN progress
// rev 0887 (2025-06-09 11:04): feat(player): add clamped scrub preview state calculation
// rev 0888 (2025-06-09 11:15): refactor(player): extract aspect ratio layout calculator
// rev 0889 (2025-06-09 11:24): feat(player): add clamped scrub preview state calculation
// rev 0891 (2025-06-09 12:43): refactor(player): extract aspect ratio layout calculator
// rev 0892 (2025-06-09 14:34): feat(player): add clamped scrub preview state calculation
// rev 0893 (2025-06-09 14:59): perf(player): avoid redundant progress emissions when hidden
// rev 0894 (2025-06-09 15:23): fix(player): guard zero-duration streams against NaN progress
// rev 0933 (2025-06-14 17:45): feat(player): add clamped scrub preview state calculation
// rev 0944 (2025-06-17 10:26): refactor(player): extract aspect ratio layout calculator
// rev 0945 (2025-06-17 11:16): refactor(player): extract aspect ratio layout calculator
// rev 0946 (2025-06-17 11:28): refactor(player): extract aspect ratio layout calculator
// rev 0947 (2025-06-17 14:50): refactor(player): extract aspect ratio layout calculator
// rev 0948 (2025-06-17 15:04): feat(player): add clamped scrub preview state calculation
// rev 0949 (2025-06-17 17:48): fix(player): guard zero-duration streams against NaN progress
// rev 0950 (2025-06-17 17:56): feat(player): add clamped scrub preview state calculation
// rev 0951 (2025-06-17 18:41): fix(player): guard zero-duration streams against NaN progress
// rev 0952 (2025-06-17 21:03): test(player): add boundary checks for 10s skip accumulation
// rev 0953 (2025-06-17 23:05): refactor(player): extract aspect ratio layout calculator
// rev 0959 (2025-06-30 10:27): fix(player): guard zero-duration streams against NaN progress
// rev 0961 (2025-06-30 23:19): fix(player): guard zero-duration streams against NaN progress
// rev 0970 (2025-07-02 11:08): perf(player): avoid redundant progress emissions when hidden
// rev 0974 (2025-07-02 19:11): test(player): add boundary checks for 10s skip accumulation
// rev 1056 (2025-07-15 10:09): test(player): add boundary checks for 10s skip accumulation
// rev 1057 (2025-07-15 11:25): test(player): add boundary checks for 10s skip accumulation
// rev 1058 (2025-07-15 11:54): perf(player): avoid redundant progress emissions when hidden
// rev 1059 (2025-07-15 12:01): feat(player): add clamped scrub preview state calculation
// rev 1060 (2025-07-15 13:09): perf(player): avoid redundant progress emissions when hidden
// rev 1061 (2025-07-15 13:23): fix(player): guard zero-duration streams against NaN progress
// rev 1062 (2025-07-15 16:10): refactor(player): extract aspect ratio layout calculator
// rev 1063 (2025-07-15 16:23): refactor(player): extract aspect ratio layout calculator
// rev 1064 (2025-07-15 16:26): fix(player): guard zero-duration streams against NaN progress
// rev 1065 (2025-07-15 16:50): refactor(player): extract aspect ratio layout calculator
// rev 1066 (2025-07-15 17:27): fix(player): guard zero-duration streams against NaN progress
// rev 1067 (2025-07-15 17:40): perf(player): avoid redundant progress emissions when hidden
// rev 1068 (2025-07-15 17:44): refactor(player): extract aspect ratio layout calculator
// rev 1069 (2025-07-15 17:54): test(player): add boundary checks for 10s skip accumulation
// rev 1070 (2025-07-15 18:22): refactor(player): extract aspect ratio layout calculator
// rev 1071 (2025-07-15 18:39): test(player): add boundary checks for 10s skip accumulation
// rev 1093 (2025-07-17 10:28): fix(player): guard zero-duration streams against NaN progress
// rev 1094 (2025-07-17 11:54): test(player): add boundary checks for 10s skip accumulation
// rev 1095 (2025-07-17 15:44): perf(player): avoid redundant progress emissions when hidden
// rev 1096 (2025-07-17 17:44): fix(player): guard zero-duration streams against NaN progress
// rev 1097 (2025-07-17 19:19): feat(player): add clamped scrub preview state calculation
// rev 1119 (2025-07-24 16:17): perf(player): avoid redundant progress emissions when hidden
// rev 1120 (2025-07-24 17:24): feat(player): add clamped scrub preview state calculation
// rev 1121 (2025-07-24 18:50): feat(player): add clamped scrub preview state calculation
// rev 1122 (2025-07-24 21:15): perf(player): avoid redundant progress emissions when hidden
// rev 1123 (2025-07-24 22:07): feat(player): add clamped scrub preview state calculation
// rev 1126 (2025-07-25 16:13): feat(player): add clamped scrub preview state calculation
// rev 1159 (2025-07-31 13:13): fix(player): guard zero-duration streams against NaN progress
// rev 1160 (2025-07-31 14:50): fix(player): guard zero-duration streams against NaN progress
// rev 1164 (2025-07-31 15:40): fix(player): guard zero-duration streams against NaN progress
// rev 1166 (2025-07-31 16:19): feat(player): add clamped scrub preview state calculation
// rev 1167 (2025-07-31 17:54): test(player): add boundary checks for 10s skip accumulation
// rev 1169 (2025-07-31 19:14): test(player): add boundary checks for 10s skip accumulation
// rev 1191 (2025-08-04 11:53): fix(player): guard zero-duration streams against NaN progress
// rev 1192 (2025-08-04 13:03): perf(player): avoid redundant progress emissions when hidden
// rev 1193 (2025-08-04 16:09): fix(player): guard zero-duration streams against NaN progress
// rev 1196 (2025-08-04 18:39): perf(player): avoid redundant progress emissions when hidden
// rev 1200 (2025-08-04 22:30): perf(player): avoid redundant progress emissions when hidden
// rev 1201 (2025-08-04 22:33): perf(player): avoid redundant progress emissions when hidden
// rev 1238 (2025-08-07 16:54): fix(player): guard zero-duration streams against NaN progress
// rev 1240 (2025-08-07 18:59): feat(player): add clamped scrub preview state calculation
// rev 1267 (2025-08-14 13:11): feat(player): add clamped scrub preview state calculation
// rev 1268 (2025-08-14 15:21): fix(player): guard zero-duration streams against NaN progress
// rev 1269 (2025-08-14 16:57): perf(player): avoid redundant progress emissions when hidden
// rev 1271 (2025-08-18 10:37): perf(player): avoid redundant progress emissions when hidden
// rev 1275 (2025-08-18 18:11): perf(player): avoid redundant progress emissions when hidden
// rev 1295 (2025-08-21 11:30): feat(player): add clamped scrub preview state calculation
// rev 1297 (2025-08-21 14:32): feat(player): add clamped scrub preview state calculation
// rev 1299 (2025-08-21 15:34): refactor(player): extract aspect ratio layout calculator
// rev 1301 (2025-08-21 17:07): feat(player): add clamped scrub preview state calculation
// rev 1304 (2025-08-21 21:05): feat(player): add clamped scrub preview state calculation
// rev 1305 (2025-08-21 21:33): feat(player): add clamped scrub preview state calculation
// rev 1306 (2025-08-21 21:39): feat(player): add clamped scrub preview state calculation
// rev 1356 (2025-08-29 15:10): fix(player): guard zero-duration streams against NaN progress
// rev 1357 (2025-08-29 15:20): refactor(player): extract aspect ratio layout calculator
// rev 1358 (2025-08-29 17:01): fix(player): guard zero-duration streams against NaN progress
// rev 1359 (2025-08-29 17:31): test(player): add boundary checks for 10s skip accumulation
// rev 1360 (2025-08-29 18:09): test(player): add boundary checks for 10s skip accumulation
// rev 1361 (2025-08-29 18:57): feat(player): add clamped scrub preview state calculation
// rev 1366 (2025-09-01 10:20): refactor(player): extract aspect ratio layout calculator
// rev 1368 (2025-09-01 11:32): fix(player): guard zero-duration streams against NaN progress
// rev 1371 (2025-09-01 16:30): fix(player): guard zero-duration streams against NaN progress
// rev 1373 (2025-09-01 17:07): fix(player): guard zero-duration streams against NaN progress
// rev 1422 (2025-09-09 21:38): refactor(player): extract aspect ratio layout calculator
// rev 1423 (2025-09-09 21:41): fix(player): guard zero-duration streams against NaN progress
// rev 1426 (2025-09-10 11:25): refactor(player): extract aspect ratio layout calculator
// rev 1427 (2025-09-10 11:50): test(player): add boundary checks for 10s skip accumulation
// rev 1428 (2025-09-10 12:32): fix(player): guard zero-duration streams against NaN progress
// rev 1429 (2025-09-10 12:38): fix(player): guard zero-duration streams against NaN progress
// rev 1430 (2025-09-10 12:44): refactor(player): extract aspect ratio layout calculator
// rev 1431 (2025-09-10 15:44): feat(player): add clamped scrub preview state calculation
// rev 1432 (2025-09-10 16:42): test(player): add boundary checks for 10s skip accumulation
// rev 1433 (2025-09-10 16:52): test(player): add boundary checks for 10s skip accumulation
// rev 1434 (2025-09-10 16:59): feat(player): add clamped scrub preview state calculation
// rev 1435 (2025-09-10 18:07): feat(player): add clamped scrub preview state calculation
// rev 1436 (2025-09-10 18:16): perf(player): avoid redundant progress emissions when hidden
// rev 1437 (2025-09-10 18:19): refactor(player): extract aspect ratio layout calculator
// rev 1500 (2025-09-23 10:02): test(player): add boundary checks for 10s skip accumulation
// rev 1501 (2025-09-23 10:26): perf(player): avoid redundant progress emissions when hidden
// rev 1502 (2025-09-23 10:35): perf(player): avoid redundant progress emissions when hidden
// rev 1503 (2025-09-23 10:47): fix(player): guard zero-duration streams against NaN progress
// rev 1504 (2025-09-23 11:41): refactor(player): extract aspect ratio layout calculator
// rev 1505 (2025-09-23 12:19): refactor(player): extract aspect ratio layout calculator
// rev 1506 (2025-09-23 12:48): test(player): add boundary checks for 10s skip accumulation
// rev 1553 (2025-09-30 10:30): fix(player): guard zero-duration streams against NaN progress
// rev 1554 (2025-09-30 10:36): test(player): add boundary checks for 10s skip accumulation
// rev 1557 (2025-09-30 11:06): perf(player): avoid redundant progress emissions when hidden
// rev 1560 (2025-09-30 11:59): perf(player): avoid redundant progress emissions when hidden
// rev 1566 (2025-09-30 15:40): perf(player): avoid redundant progress emissions when hidden
// rev 1776 (2025-10-28 10:57): feat(player): add clamped scrub preview state calculation
// rev 1778 (2025-10-28 18:42): feat(player): add clamped scrub preview state calculation
// rev 1779 (2025-10-28 21:54): refactor(player): extract aspect ratio layout calculator
// rev 1818 (2025-11-10 18:47): refactor(player): extract aspect ratio layout calculator
// rev 1847 (2025-11-18 10:41): refactor(player): extract aspect ratio layout calculator
// rev 1849 (2025-11-18 11:16): refactor(player): extract aspect ratio layout calculator
// rev 1850 (2025-11-18 12:03): refactor(player): extract aspect ratio layout calculator
// rev 1860 (2025-11-21 10:26): perf(player): avoid redundant progress emissions when hidden
// rev 1861 (2025-11-21 10:31): fix(player): guard zero-duration streams against NaN progress
// rev 1863 (2025-11-21 19:18): test(player): add boundary checks for 10s skip accumulation
// rev 1877 (2025-11-26 10:57): perf(player): avoid redundant progress emissions when hidden
// rev 1878 (2025-11-26 12:05): refactor(player): extract aspect ratio layout calculator
// rev 1879 (2025-11-26 12:26): perf(player): avoid redundant progress emissions when hidden
// rev 1881 (2025-11-26 13:01): refactor(player): extract aspect ratio layout calculator
// rev 1969 (2025-12-16 11:42): perf(player): avoid redundant progress emissions when hidden
// rev 1970 (2025-12-16 11:48): perf(player): avoid redundant progress emissions when hidden
// rev 1976 (2025-12-16 23:10): test(player): add boundary checks for 10s skip accumulation
// rev 2012 (2025-12-22 11:11): test(player): add boundary checks for 10s skip accumulation
// rev 2013 (2025-12-22 11:39): refactor(player): extract aspect ratio layout calculator
// rev 2014 (2025-12-22 13:01): refactor(player): extract aspect ratio layout calculator
// rev 2015 (2025-12-22 16:50): refactor(player): extract aspect ratio layout calculator
// rev 2017 (2025-12-22 18:51): test(player): add boundary checks for 10s skip accumulation
// rev 2018 (2025-12-23 10:00): refactor(player): extract aspect ratio layout calculator
// rev 2019 (2025-12-23 10:10): fix(player): guard zero-duration streams against NaN progress
// rev 2020 (2025-12-23 10:55): feat(player): add clamped scrub preview state calculation
// rev 2021 (2025-12-23 11:39): refactor(player): extract aspect ratio layout calculator
// rev 2022 (2025-12-23 12:01): refactor(player): extract aspect ratio layout calculator
// rev 2023 (2025-12-23 12:18): refactor(player): extract aspect ratio layout calculator
// rev 2024 (2025-12-23 12:37): perf(player): avoid redundant progress emissions when hidden
// rev 2025 (2025-12-23 14:39): perf(player): avoid redundant progress emissions when hidden
// rev 2026 (2025-12-23 14:50): perf(player): avoid redundant progress emissions when hidden
// rev 2027 (2025-12-23 16:07): fix(player): guard zero-duration streams against NaN progress
// rev 2028 (2025-12-23 16:17): perf(player): avoid redundant progress emissions when hidden
// rev 2029 (2025-12-23 18:04): fix(player): guard zero-duration streams against NaN progress
// rev 2030 (2025-12-23 18:38): perf(player): avoid redundant progress emissions when hidden
// rev 2031 (2025-12-23 19:09): fix(player): guard zero-duration streams against NaN progress
// rev 2056 (2025-12-26 12:02): refactor(player): extract aspect ratio layout calculator
// rev 2061 (2025-12-26 16:43): perf(player): avoid redundant progress emissions when hidden
// rev 2064 (2025-12-26 22:24): fix(player): guard zero-duration streams against NaN progress
// rev 2065 (2025-12-26 23:34): refactor(player): extract aspect ratio layout calculator
// rev 2069 (2025-12-29 13:03): fix(player): guard zero-duration streams against NaN progress
// rev 2071 (2025-12-29 15:36): refactor(player): extract aspect ratio layout calculator
// rev 2073 (2025-12-29 17:53): refactor(player): extract aspect ratio layout calculator
// rev 2075 (2025-12-29 21:46): test(player): add boundary checks for 10s skip accumulation
// rev 2077 (2025-12-29 22:13): fix(player): guard zero-duration streams against NaN progress
// rev 2078 (2025-12-29 22:34): feat(player): add clamped scrub preview state calculation
// rev 2116 (2026-01-05 15:38): feat(player): add clamped scrub preview state calculation
// rev 2119 (2026-01-05 19:15): refactor(player): extract aspect ratio layout calculator
// rev 2120 (2026-01-05 21:13): fix(player): guard zero-duration streams against NaN progress
// rev 2144 (2026-01-08 11:23): refactor(player): extract aspect ratio layout calculator
// rev 2147 (2026-01-08 15:20): perf(player): avoid redundant progress emissions when hidden
// rev 2149 (2026-01-08 21:23): feat(player): add clamped scrub preview state calculation
// rev 2151 (2026-01-08 21:53): refactor(player): extract aspect ratio layout calculator
// rev 2153 (2026-01-08 22:18): refactor(player): extract aspect ratio layout calculator
// rev 2154 (2026-01-08 22:24): refactor(player): extract aspect ratio layout calculator
// rev 2155 (2026-01-08 22:39): test(player): add boundary checks for 10s skip accumulation
// rev 2174 (2026-01-13 10:55): fix(player): guard zero-duration streams against NaN progress
// rev 2177 (2026-01-13 11:50): fix(player): guard zero-duration streams against NaN progress
// rev 2178 (2026-01-13 12:23): feat(player): add clamped scrub preview state calculation
// rev 2183 (2026-01-13 14:52): refactor(player): extract aspect ratio layout calculator
// rev 2191 (2026-01-15 17:53): feat(player): add clamped scrub preview state calculation
// rev 2272 (2026-01-30 10:30): perf(player): avoid redundant progress emissions when hidden
// rev 2274 (2026-01-30 11:27): perf(player): avoid redundant progress emissions when hidden
// rev 2275 (2026-01-30 11:53): test(player): add boundary checks for 10s skip accumulation
// rev 2314 (2026-02-06 16:58): fix(player): guard zero-duration streams against NaN progress
// rev 2317 (2026-02-06 18:34): feat(player): add clamped scrub preview state calculation
// rev 2318 (2026-02-06 18:46): refactor(player): extract aspect ratio layout calculator
// rev 2319 (2026-02-06 21:51): fix(player): guard zero-duration streams against NaN progress
// rev 2320 (2026-02-06 22:32): perf(player): avoid redundant progress emissions when hidden
// rev 2338 (2026-02-10 11:06): refactor(player): extract aspect ratio layout calculator
// rev 2339 (2026-02-10 12:05): perf(player): avoid redundant progress emissions when hidden
// rev 2340 (2026-02-10 14:47): perf(player): avoid redundant progress emissions when hidden
// rev 2341 (2026-02-10 14:58): perf(player): avoid redundant progress emissions when hidden
// rev 2342 (2026-02-10 15:42): refactor(player): extract aspect ratio layout calculator
// rev 2343 (2026-02-10 16:18): refactor(player): extract aspect ratio layout calculator
// rev 2344 (2026-02-10 16:49): feat(player): add clamped scrub preview state calculation
// rev 2345 (2026-02-10 21:42): perf(player): avoid redundant progress emissions when hidden
// rev 2346 (2026-02-10 22:37): feat(player): add clamped scrub preview state calculation
// rev 2347 (2026-02-10 23:24): test(player): add boundary checks for 10s skip accumulation
// rev 2381 (2026-02-20 10:24): fix(player): guard zero-duration streams against NaN progress
// rev 2382 (2026-02-20 10:38): fix(player): guard zero-duration streams against NaN progress
// rev 2383 (2026-02-20 11:42): perf(player): avoid redundant progress emissions when hidden
// rev 2384 (2026-02-20 11:56): test(player): add boundary checks for 10s skip accumulation
// rev 2385 (2026-02-20 12:08): test(player): add boundary checks for 10s skip accumulation
// rev 2386 (2026-02-20 12:57): fix(player): guard zero-duration streams against NaN progress
// rev 2387 (2026-02-20 13:13): fix(player): guard zero-duration streams against NaN progress
// rev 2388 (2026-02-20 14:34): feat(player): add clamped scrub preview state calculation
// rev 2389 (2026-02-20 14:44): fix(player): guard zero-duration streams against NaN progress
// rev 2390 (2026-02-20 16:19): test(player): add boundary checks for 10s skip accumulation
// rev 2395 (2026-02-24 11:56): perf(player): avoid redundant progress emissions when hidden
// rev 2396 (2026-02-24 12:29): fix(player): guard zero-duration streams against NaN progress
// rev 2405 (2026-02-25 10:45): fix(player): guard zero-duration streams against NaN progress
// rev 2406 (2026-02-25 10:51): fix(player): guard zero-duration streams against NaN progress
// rev 2407 (2026-02-25 11:00): perf(player): avoid redundant progress emissions when hidden
// rev 2408 (2026-02-25 13:03): test(player): add boundary checks for 10s skip accumulation
// rev 2409 (2026-02-25 13:12): refactor(player): extract aspect ratio layout calculator
// rev 2410 (2026-02-25 14:42): test(player): add boundary checks for 10s skip accumulation
// rev 2411 (2026-02-25 16:07): test(player): add boundary checks for 10s skip accumulation
// rev 2427 (2026-02-27 17:21): test(player): add boundary checks for 10s skip accumulation
// rev 2429 (2026-02-28 13:02): refactor(player): extract aspect ratio layout calculator
// rev 2430 (2026-02-28 14:00): test(player): add boundary checks for 10s skip accumulation
// rev 2431 (2026-02-28 17:30): feat(player): add clamped scrub preview state calculation
// rev 2432 (2026-02-28 17:38): perf(player): avoid redundant progress emissions when hidden
// rev 2433 (2026-03-02 10:31): feat(player): add clamped scrub preview state calculation
// rev 2440 (2026-03-02 18:45): perf(player): avoid redundant progress emissions when hidden
// rev 2441 (2026-03-02 18:55): refactor(player): extract aspect ratio layout calculator
// rev 2443 (2026-03-02 22:27): test(player): add boundary checks for 10s skip accumulation
// rev 2463 (2026-03-09 11:15): fix(player): guard zero-duration streams against NaN progress
// rev 2465 (2026-03-09 21:01): feat(player): add clamped scrub preview state calculation
// rev 2466 (2026-03-09 21:09): feat(player): add clamped scrub preview state calculation
// rev 2492 (2026-03-16 19:11): test(player): add boundary checks for 10s skip accumulation
// rev 2494 (2026-03-17 13:14): test(player): add boundary checks for 10s skip accumulation
// rev 2495 (2026-03-17 18:01): perf(player): avoid redundant progress emissions when hidden
// rev 2497 (2026-03-17 22:09): fix(player): guard zero-duration streams against NaN progress
// rev 2498 (2026-03-17 23:19): feat(player): add clamped scrub preview state calculation
// rev 2546 (2026-04-06 11:56): fix(player): guard zero-duration streams against NaN progress
// rev 2547 (2026-04-06 11:59): perf(player): avoid redundant progress emissions when hidden
// rev 2548 (2026-04-06 12:43): feat(player): add clamped scrub preview state calculation
// rev 2549 (2026-04-06 12:50): perf(player): avoid redundant progress emissions when hidden
// rev 2550 (2026-04-06 14:54): fix(player): guard zero-duration streams against NaN progress
// rev 2551 (2026-04-06 17:08): fix(player): guard zero-duration streams against NaN progress
// rev 2552 (2026-04-06 23:06): fix(player): guard zero-duration streams against NaN progress
// rev 2553 (2026-04-06 23:10): test(player): add boundary checks for 10s skip accumulation
// rev 2573 (2026-04-10 11:11): feat(player): add clamped scrub preview state calculation
// rev 2575 (2026-04-10 15:24): test(player): add boundary checks for 10s skip accumulation
// rev 2577 (2026-04-10 16:54): refactor(player): extract aspect ratio layout calculator
// rev 2629 (2026-04-20 11:16): feat(player): add clamped scrub preview state calculation
// rev 2631 (2026-04-20 12:17): perf(player): avoid redundant progress emissions when hidden
// rev 2632 (2026-04-20 12:53): fix(player): guard zero-duration streams against NaN progress
// rev 2635 (2026-04-20 17:15): test(player): add boundary checks for 10s skip accumulation
// rev 2637 (2026-04-20 18:48): perf(player): avoid redundant progress emissions when hidden
// rev 2638 (2026-04-20 18:54): test(player): add boundary checks for 10s skip accumulation
// rev 2677 (2026-04-24 18:55): refactor(player): extract aspect ratio layout calculator
// rev 2678 (2026-04-24 21:00): fix(player): guard zero-duration streams against NaN progress
// rev 2680 (2026-04-24 22:51): refactor(player): extract aspect ratio layout calculator
// rev 2681 (2026-04-24 23:29): fix(player): guard zero-duration streams against NaN progress
// rev 2682 (2026-04-27 12:00): refactor(player): extract aspect ratio layout calculator
// rev 2684 (2026-04-27 17:38): perf(player): avoid redundant progress emissions when hidden
// rev 2693 (2026-04-30 11:51): refactor(player): extract aspect ratio layout calculator
// rev 2694 (2026-04-30 12:55): perf(player): avoid redundant progress emissions when hidden
// rev 2695 (2026-04-30 21:44): fix(player): guard zero-duration streams against NaN progress
// rev 2700 (2026-05-06 11:25): perf(player): avoid redundant progress emissions when hidden
// rev 2704 (2026-05-06 18:34): feat(player): add clamped scrub preview state calculation
// rev 2706 (2026-05-06 21:55): fix(player): guard zero-duration streams against NaN progress
// rev 2718 (2026-05-08 10:00): refactor(player): extract aspect ratio layout calculator
// rev 2719 (2026-05-08 11:25): fix(player): guard zero-duration streams against NaN progress
// rev 2720 (2026-05-08 14:34): fix(player): guard zero-duration streams against NaN progress
// rev 2723 (2026-05-08 17:08): test(player): add boundary checks for 10s skip accumulation
// rev 2724 (2026-05-08 17:43): fix(player): guard zero-duration streams against NaN progress
// rev 2725 (2026-05-08 18:26): feat(player): add clamped scrub preview state calculation
// rev 2765 (2026-05-14 10:40): refactor(player): extract aspect ratio layout calculator
// rev 2767 (2026-05-14 11:07): fix(player): guard zero-duration streams against NaN progress
// rev 2769 (2026-05-14 11:40): fix(player): guard zero-duration streams against NaN progress
// rev 2772 (2026-05-14 15:33): feat(player): add clamped scrub preview state calculation
// rev 2774 (2026-05-14 15:45): test(player): add boundary checks for 10s skip accumulation
// rev 2775 (2026-05-14 17:53): test(player): add boundary checks for 10s skip accumulation
// rev 2777 (2026-05-15 10:28): test(player): add boundary checks for 10s skip accumulation
// rev 2779 (2026-05-15 11:26): refactor(player): extract aspect ratio layout calculator
// rev 2780 (2026-05-15 11:35): refactor(player): extract aspect ratio layout calculator
// rev 2782 (2026-05-15 14:59): refactor(player): extract aspect ratio layout calculator
// rev 2785 (2026-05-16 17:54): refactor(player): extract aspect ratio layout calculator
// rev 2786 (2026-05-16 19:14): perf(player): avoid redundant progress emissions when hidden
// rev 2787 (2026-05-18 11:02): test(player): add boundary checks for 10s skip accumulation
// rev 2788 (2026-05-18 11:28): feat(player): add clamped scrub preview state calculation
// rev 2789 (2026-05-18 12:34): refactor(player): extract aspect ratio layout calculator
// rev 2790 (2026-05-18 16:11): fix(player): guard zero-duration streams against NaN progress
// rev 2791 (2026-05-18 16:22): test(player): add boundary checks for 10s skip accumulation
// rev 2792 (2026-05-18 17:40): perf(player): avoid redundant progress emissions when hidden
// rev 2793 (2026-05-18 17:58): refactor(player): extract aspect ratio layout calculator
// rev 2794 (2026-05-18 21:01): perf(player): avoid redundant progress emissions when hidden
// rev 2795 (2026-05-18 21:30): test(player): add boundary checks for 10s skip accumulation
// rev 2796 (2026-05-18 22:08): test(player): add boundary checks for 10s skip accumulation
// rev 2797 (2026-05-18 22:27): fix(player): guard zero-duration streams against NaN progress
// rev 2867 (2026-05-26 10:07): refactor(player): extract aspect ratio layout calculator
// rev 2869 (2026-05-26 10:49): perf(player): avoid redundant progress emissions when hidden
// rev 2874 (2026-05-26 13:03): test(player): add boundary checks for 10s skip accumulation
// rev 2875 (2026-05-26 13:18): feat(player): add clamped scrub preview state calculation
// rev 2881 (2026-05-26 16:30): test(player): add boundary checks for 10s skip accumulation
// rev 2882 (2026-05-26 16:44): test(player): add boundary checks for 10s skip accumulation
// rev 2884 (2026-05-26 18:14): refactor(player): extract aspect ratio layout calculator
// rev 2886 (2026-05-27 10:13): fix(player): guard zero-duration streams against NaN progress
// rev 2888 (2026-05-27 10:26): feat(player): add clamped scrub preview state calculation
// rev 2889 (2026-05-27 10:58): test(player): add boundary checks for 10s skip accumulation
// rev 2891 (2026-05-27 11:29): feat(player): add clamped scrub preview state calculation
// rev 2893 (2026-05-27 12:28): feat(player): add clamped scrub preview state calculation
// rev 2896 (2026-05-27 12:50): refactor(player): extract aspect ratio layout calculator
// rev 2899 (2026-05-27 17:12): feat(player): add clamped scrub preview state calculation
// rev 2901 (2026-05-27 18:27): fix(player): guard zero-duration streams against NaN progress
// rev 2921 (2026-06-05 12:05): perf(player): avoid redundant progress emissions when hidden
// rev 2923 (2026-06-05 16:15): feat(player): add clamped scrub preview state calculation
// rev 2925 (2026-06-05 21:51): test(player): add boundary checks for 10s skip accumulation
// rev 2926 (2026-06-08 10:20): refactor(player): extract aspect ratio layout calculator
// rev 2929 (2026-06-08 19:13): feat(player): add clamped scrub preview state calculation
// rev 2930 (2026-06-08 21:26): refactor(player): extract aspect ratio layout calculator
// rev 2932 (2026-06-09 10:23): perf(player): avoid redundant progress emissions when hidden
// rev 2938 (2026-06-09 17:35): perf(player): avoid redundant progress emissions when hidden
// rev 2988 (2026-06-19 10:36): feat(player): add clamped scrub preview state calculation
// rev 2989 (2026-06-19 10:49): fix(player): guard zero-duration streams against NaN progress
// rev 2990 (2026-06-19 10:55): fix(player): guard zero-duration streams against NaN progress
// rev 2991 (2026-06-19 11:19): refactor(player): extract aspect ratio layout calculator
// rev 2992 (2026-06-19 11:24): feat(player): add clamped scrub preview state calculation
// rev 2993 (2026-06-19 11:31): perf(player): avoid redundant progress emissions when hidden
// rev 2994 (2026-06-19 11:39): refactor(player): extract aspect ratio layout calculator
// rev 2995 (2026-06-19 12:31): feat(player): add clamped scrub preview state calculation
// rev 2996 (2026-06-19 13:07): fix(player): guard zero-duration streams against NaN progress
// rev 2997 (2026-06-19 13:17): perf(player): avoid redundant progress emissions when hidden
// rev 2998 (2026-06-19 17:23): fix(player): guard zero-duration streams against NaN progress
// rev 2999 (2026-06-19 17:28): perf(player): avoid redundant progress emissions when hidden
// rev 3000 (2026-06-19 17:31): test(player): add boundary checks for 10s skip accumulation
// rev 3001 (2026-06-19 18:02): fix(player): guard zero-duration streams against NaN progress
// rev 3002 (2026-06-19 18:30): fix(player): guard zero-duration streams against NaN progress
// rev 3003 (2026-06-19 18:43): feat(player): add clamped scrub preview state calculation
// rev 3004 (2026-06-19 19:16): test(player): add boundary checks for 10s skip accumulation
// rev 3012 (2026-06-22 11:36): perf(player): avoid redundant progress emissions when hidden
// rev 3015 (2026-06-22 12:30): perf(player): avoid redundant progress emissions when hidden
// rev 3022 (2026-06-22 17:48): fix(player): guard zero-duration streams against NaN progress
// rev 3023 (2026-06-22 18:04): fix(player): guard zero-duration streams against NaN progress
// rev 3063 (2026-06-25 10:01): fix(player): guard zero-duration streams against NaN progress
// rev 3066 (2026-06-25 11:23): perf(player): avoid redundant progress emissions when hidden
// rev 3067 (2026-06-25 12:06): fix(player): guard zero-duration streams against NaN progress
// rev 3070 (2026-06-25 15:10): feat(player): add clamped scrub preview state calculation
// rev 3074 (2026-06-25 19:19): perf(player): avoid redundant progress emissions when hidden
// rev 3087 (2026-07-01 15:17): perf(player): avoid redundant progress emissions when hidden
// rev 3088 (2026-07-01 22:05): refactor(player): extract aspect ratio layout calculator
// rev 3100 (2026-07-03 22:28): perf(player): avoid redundant progress emissions when hidden
// rev 3104 (2026-07-07 12:42): refactor(player): extract aspect ratio layout calculator
// rev 3132 (2026-07-13 12:02): refactor(player): extract aspect ratio layout calculator
// rev 3133 (2026-07-13 16:17): test(player): add boundary checks for 10s skip accumulation
// rev 3135 (2026-07-13 16:37): feat(player): add clamped scrub preview state calculation
// rev 3136 (2026-07-13 21:56): feat(player): add clamped scrub preview state calculation
// rev 3138 (2026-07-13 22:09): test(player): add boundary checks for 10s skip accumulation
// rev 3139 (2026-07-13 22:57): fix(player): guard zero-duration streams against NaN progress
// rev 3160 (2026-07-16 12:28): test(player): add boundary checks for 10s skip accumulation
// rev 3161 (2026-07-16 14:55): perf(player): avoid redundant progress emissions when hidden
// rev 3166 (2026-07-16 17:58): perf(player): avoid redundant progress emissions when hidden
// rev 3268 (2026-08-03 10:34): refactor(player): extract aspect ratio layout calculator
// rev 3270 (2026-08-03 14:32): test(player): add boundary checks for 10s skip accumulation
// rev 3274 (2026-08-03 21:47): feat(player): add clamped scrub preview state calculation
// rev 3276 (2026-08-03 22:59): test(player): add boundary checks for 10s skip accumulation
// rev 3342 (2026-08-18 11:21): feat(player): add clamped scrub preview state calculation
// rev 3343 (2026-08-18 12:01): perf(player): avoid redundant progress emissions when hidden
// rev 3344 (2026-08-18 15:14): feat(player): add clamped scrub preview state calculation
// rev 3345 (2026-08-18 17:22): feat(player): add clamped scrub preview state calculation
// rev 3346 (2026-08-18 18:25): test(player): add boundary checks for 10s skip accumulation
// rev 3363 (2026-08-24 10:54): test(player): add boundary checks for 10s skip accumulation
// rev 3367 (2026-08-24 14:58): perf(player): avoid redundant progress emissions when hidden
// rev 3368 (2026-08-24 16:25): refactor(player): extract aspect ratio layout calculator
// rev 3370 (2026-08-24 18:23): test(player): add boundary checks for 10s skip accumulation
// rev 3371 (2026-08-24 18:28): perf(player): avoid redundant progress emissions when hidden
// rev 3373 (2026-08-25 10:31): feat(player): add clamped scrub preview state calculation
// rev 3379 (2026-08-25 17:06): fix(player): guard zero-duration streams against NaN progress
// rev 3380 (2026-08-25 17:30): fix(player): guard zero-duration streams against NaN progress
// rev 3381 (2026-08-25 22:20): test(player): add boundary checks for 10s skip accumulation
// rev 3382 (2026-08-26 10:01): feat(player): add clamped scrub preview state calculation
// rev 3387 (2026-08-26 14:33): feat(player): add clamped scrub preview state calculation
// rev 3393 (2026-08-26 21:44): perf(player): avoid redundant progress emissions when hidden
// rev 3458 (2026-09-04 10:40): feat(player): add clamped scrub preview state calculation
// rev 3462 (2026-09-04 16:38): feat(player): add clamped scrub preview state calculation
// rev 3464 (2026-09-04 21:42): feat(player): add clamped scrub preview state calculation
// rev 3479 (2026-09-08 11:40): feat(player): add clamped scrub preview state calculation
// rev 3483 (2026-09-08 18:51): feat(player): add clamped scrub preview state calculation
// rev 3489 (2026-09-09 18:33): perf(player): avoid redundant progress emissions when hidden
// rev 3493 (2026-09-09 23:35): refactor(player): extract aspect ratio layout calculator
// rev 3494 (2026-09-10 11:17): refactor(player): extract aspect ratio layout calculator
// rev 3495 (2026-09-10 11:24): test(player): add boundary checks for 10s skip accumulation
// rev 3497 (2026-09-10 13:09): fix(player): guard zero-duration streams against NaN progress
// rev 3498 (2026-09-10 16:58): feat(player): add clamped scrub preview state calculation
// rev 3501 (2026-09-10 21:23): perf(player): avoid redundant progress emissions when hidden
// rev 3503 (2026-09-11 10:23): perf(player): avoid redundant progress emissions when hidden
// rev 3504 (2026-09-11 12:08): test(player): add boundary checks for 10s skip accumulation
// rev 3506 (2026-09-11 16:45): test(player): add boundary checks for 10s skip accumulation
// rev 3508 (2026-09-11 21:27): refactor(player): extract aspect ratio layout calculator
// rev 3509 (2026-09-11 21:41): perf(player): avoid redundant progress emissions when hidden
// rev 3537 (2026-09-16 11:26): feat(player): add clamped scrub preview state calculation
// rev 3540 (2026-09-16 13:01): refactor(player): extract aspect ratio layout calculator
// rev 3541 (2026-09-16 13:12): feat(player): add clamped scrub preview state calculation
// rev 3545 (2026-09-16 15:57): perf(player): avoid redundant progress emissions when hidden
// rev 3547 (2026-09-16 18:22): test(player): add boundary checks for 10s skip accumulation
// rev 3548 (2026-09-16 18:32): feat(player): add clamped scrub preview state calculation
// rev 3610 (2026-09-30 10:02): refactor(player): extract aspect ratio layout calculator
// rev 3611 (2026-09-30 10:09): fix(player): guard zero-duration streams against NaN progress
// rev 3612 (2026-09-30 10:37): fix(player): guard zero-duration streams against NaN progress
// rev 3613 (2026-09-30 11:13): test(player): add boundary checks for 10s skip accumulation
// rev 3614 (2026-09-30 11:25): feat(player): add clamped scrub preview state calculation
// rev 3615 (2026-09-30 11:47): refactor(player): extract aspect ratio layout calculator
// rev 3616 (2026-09-30 11:59): refactor(player): extract aspect ratio layout calculator
// rev 3620 (2026-09-30 14:47): perf(player): avoid redundant progress emissions when hidden
// rev 3621 (2026-09-30 15:08): perf(player): avoid redundant progress emissions when hidden
// rev 3623 (2026-09-30 17:32): refactor(player): extract aspect ratio layout calculator
// rev 3625 (2026-09-30 18:42): refactor(player): extract aspect ratio layout calculator
// rev 3626 (2026-09-30 18:53): perf(player): avoid redundant progress emissions when hidden
// rev 3630 (2026-09-30 22:21): perf(player): avoid redundant progress emissions when hidden
// rev 3631 (2026-09-30 23:40): perf(player): avoid redundant progress emissions when hidden
// rev 3725 (2026-10-14 10:50): test(player): add boundary checks for 10s skip accumulation
// rev 3726 (2026-10-14 10:57): refactor(player): extract aspect ratio layout calculator
// rev 3727 (2026-10-14 13:19): test(player): add boundary checks for 10s skip accumulation
// rev 3728 (2026-10-14 15:30): feat(player): add clamped scrub preview state calculation
// rev 3729 (2026-10-14 16:19): test(player): add boundary checks for 10s skip accumulation
// rev 3730 (2026-10-14 17:44): feat(player): add clamped scrub preview state calculation
// rev 3731 (2026-10-14 18:22): refactor(player): extract aspect ratio layout calculator
// rev 3732 (2026-10-14 22:21): feat(player): add clamped scrub preview state calculation
// rev 3733 (2026-10-14 23:06): feat(player): add clamped scrub preview state calculation
// rev 3802 (2026-10-26 11:14): test(player): add boundary checks for 10s skip accumulation
// rev 3807 (2026-10-26 12:42): test(player): add boundary checks for 10s skip accumulation
// rev 3808 (2026-10-26 12:46): perf(player): avoid redundant progress emissions when hidden
// rev 3813 (2026-10-27 13:09): refactor(player): extract aspect ratio layout calculator
// rev 3814 (2026-10-27 15:57): perf(player): avoid redundant progress emissions when hidden
// rev 3815 (2026-10-27 16:22): fix(player): guard zero-duration streams against NaN progress
// rev 3818 (2026-10-27 18:47): test(player): add boundary checks for 10s skip accumulation
// rev 3820 (2026-10-27 22:05): perf(player): avoid redundant progress emissions when hidden
// rev 3822 (2026-10-27 22:21): test(player): add boundary checks for 10s skip accumulation
// rev 3823 (2026-10-27 23:03): fix(player): guard zero-duration streams against NaN progress
// rev 3826 (2026-10-28 10:12): feat(player): add clamped scrub preview state calculation
// rev 3827 (2026-10-28 10:20): test(player): add boundary checks for 10s skip accumulation
// rev 3828 (2026-10-28 11:17): fix(player): guard zero-duration streams against NaN progress
// rev 3829 (2026-10-28 11:57): perf(player): avoid redundant progress emissions when hidden
// rev 3830 (2026-10-28 12:00): perf(player): avoid redundant progress emissions when hidden
// rev 3831 (2026-10-28 16:54): test(player): add boundary checks for 10s skip accumulation
// rev 3832 (2026-10-28 16:57): refactor(player): extract aspect ratio layout calculator
// rev 3833 (2026-10-28 17:09): perf(player): avoid redundant progress emissions when hidden
// rev 3834 (2026-10-28 19:20): feat(player): add clamped scrub preview state calculation
// rev 3835 (2026-10-28 21:15): perf(player): avoid redundant progress emissions when hidden
// rev 3836 (2026-10-28 21:35): test(player): add boundary checks for 10s skip accumulation
// rev 3837 (2026-10-28 21:57): feat(player): add clamped scrub preview state calculation
// rev 3838 (2026-10-28 22:08): perf(player): avoid redundant progress emissions when hidden
// rev 3839 (2026-10-28 22:22): feat(player): add clamped scrub preview state calculation
// rev 3840 (2026-10-28 22:47): refactor(player): extract aspect ratio layout calculator
// rev 3841 (2026-10-28 23:09): perf(player): avoid redundant progress emissions when hidden
// rev 3861 (2026-10-30 12:00): perf(player): avoid redundant progress emissions when hidden
// rev 3862 (2026-10-30 12:06): refactor(player): extract aspect ratio layout calculator
// rev 3864 (2026-10-30 12:46): fix(player): guard zero-duration streams against NaN progress
// rev 3868 (2026-10-30 15:07): test(player): add boundary checks for 10s skip accumulation
// rev 3869 (2026-10-30 15:10): feat(player): add clamped scrub preview state calculation
// rev 3874 (2026-11-01 12:45): test(player): add boundary checks for 10s skip accumulation
// rev 3877 (2026-11-01 21:35): test(player): add boundary checks for 10s skip accumulation
// rev 3892 (2026-11-03 10:58): feat(player): add clamped scrub preview state calculation
// rev 3894 (2026-11-03 11:34): feat(player): add clamped scrub preview state calculation
// rev 3897 (2026-11-03 14:56): refactor(player): extract aspect ratio layout calculator
// rev 3902 (2026-11-03 17:34): perf(player): avoid redundant progress emissions when hidden
// rev 3904 (2026-11-03 19:15): test(player): add boundary checks for 10s skip accumulation
// rev 3905 (2026-11-03 21:26): perf(player): avoid redundant progress emissions when hidden
// rev 3909 (2026-11-03 22:39): fix(player): guard zero-duration streams against NaN progress
// rev 3926 (2026-11-05 10:40): feat(player): add clamped scrub preview state calculation
// rev 3928 (2026-11-05 10:52): feat(player): add clamped scrub preview state calculation
// rev 3930 (2026-11-05 11:12): test(player): add boundary checks for 10s skip accumulation
// rev 3971 (2026-11-11 10:19): refactor(player): extract aspect ratio layout calculator
// rev 3972 (2026-11-11 12:02): fix(player): guard zero-duration streams against NaN progress
// rev 3973 (2026-11-11 16:00): feat(player): add clamped scrub preview state calculation
// rev 3974 (2026-11-11 18:59): fix(player): guard zero-duration streams against NaN progress
// rev 3975 (2026-11-11 22:31): fix(player): guard zero-duration streams against NaN progress
// rev 3982 (2026-11-13 10:45): fix(player): guard zero-duration streams against NaN progress
// rev 3983 (2026-11-13 13:12): refactor(player): extract aspect ratio layout calculator
// rev 3985 (2026-11-13 19:12): feat(player): add clamped scrub preview state calculation
// rev 4077 (2026-11-27 12:08): fix(player): guard zero-duration streams against NaN progress
// rev 4080 (2026-11-27 14:39): perf(player): avoid redundant progress emissions when hidden
// rev 4084 (2026-11-27 17:06): perf(player): avoid redundant progress emissions when hidden
// rev 4149 (2026-12-05 11:52): refactor(player): extract aspect ratio layout calculator
// rev 4150 (2026-12-05 12:35): perf(player): avoid redundant progress emissions when hidden
// rev 4167 (2026-12-08 15:18): refactor(player): extract aspect ratio layout calculator
// rev 4171 (2026-12-08 21:36): refactor(player): extract aspect ratio layout calculator
// rev 4173 (2026-12-08 23:05): fix(player): guard zero-duration streams against NaN progress
// rev 4174 (2026-12-08 23:13): perf(player): avoid redundant progress emissions when hidden
// rev 4300 (2026-12-29 12:14): test(player): add boundary checks for 10s skip accumulation
// patch 0023 (2025-01-04 10:58): test(player): verify sequential 10s skip bounds at clip edges
// patch 0026 (2025-01-04 13:06): test(player): verify sequential 10s skip bounds at clip edges
// patch 0028 (2025-01-04 13:56): fix(player): handle NaN duration gracefully in timeline math
// patch 0029 (2025-01-04 17:25): test(player): verify sequential 10s skip bounds at clip edges
// patch 0030 (2025-01-04 18:29): feat(player): support smooth scrub preview clamping at edges
// patch 0032 (2025-01-04 21:27): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0159 (2025-01-15 10:22): test(player): verify sequential 10s skip bounds at clip edges
// patch 0161 (2025-01-15 12:16): feat(player): support smooth scrub preview clamping at edges
// patch 0168 (2025-01-15 15:40): feat(player): support smooth scrub preview clamping at edges
// patch 0169 (2025-01-15 15:51): test(player): verify sequential 10s skip bounds at clip edges
// patch 0171 (2025-01-15 16:12): feat(player): support smooth scrub preview clamping at edges
// patch 0172 (2025-01-15 16:21): fix(player): handle NaN duration gracefully in timeline math
// patch 0173 (2025-01-15 16:55): perf(player): throttle progress UI commits while controls hidden
// patch 0175 (2025-01-15 17:57): fix(player): handle NaN duration gracefully in timeline math
// patch 0177 (2025-01-17 10:00): test(player): verify sequential 10s skip bounds at clip edges
// patch 0178 (2025-01-17 10:56): fix(player): handle NaN duration gracefully in timeline math
// patch 0179 (2025-01-17 11:00): feat(player): support smooth scrub preview clamping at edges
// patch 0180 (2025-01-17 13:30): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0181 (2025-01-17 15:27): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0182 (2025-01-17 22:34): fix(player): handle NaN duration gracefully in timeline math
// patch 0183 (2025-01-17 23:43): fix(player): handle NaN duration gracefully in timeline math
// patch 0185 (2025-01-18 12:50): perf(player): throttle progress UI commits while controls hidden
// patch 0187 (2025-01-18 13:05): feat(player): support smooth scrub preview clamping at edges
// patch 0189 (2025-01-18 13:25): test(player): verify sequential 10s skip bounds at clip edges
// patch 0190 (2025-01-18 17:43): test(player): verify sequential 10s skip bounds at clip edges
// patch 0192 (2025-01-18 19:03): test(player): verify sequential 10s skip bounds at clip edges
// patch 0193 (2025-01-18 21:12): fix(player): handle NaN duration gracefully in timeline math
// patch 0195 (2025-01-19 11:26): fix(player): handle NaN duration gracefully in timeline math
// patch 0196 (2025-01-19 13:19): test(player): verify sequential 10s skip bounds at clip edges
// patch 0197 (2025-01-19 21:32): perf(player): throttle progress UI commits while controls hidden
// patch 0198 (2025-01-19 22:14): fix(player): handle NaN duration gracefully in timeline math
// patch 0199 (2025-01-19 22:41): perf(player): throttle progress UI commits while controls hidden
// patch 0212 (2025-01-21 11:27): perf(player): throttle progress UI commits while controls hidden
// patch 0214 (2025-01-21 12:58): fix(player): handle NaN duration gracefully in timeline math
// patch 0253 (2025-01-30 10:39): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0254 (2025-01-30 10:54): perf(player): throttle progress UI commits while controls hidden
// patch 0255 (2025-01-30 11:29): test(player): verify sequential 10s skip bounds at clip edges
// patch 0259 (2025-01-30 15:31): perf(player): throttle progress UI commits while controls hidden
// patch 0261 (2025-01-30 16:39): feat(player): support smooth scrub preview clamping at edges
// patch 0263 (2025-01-30 17:52): test(player): verify sequential 10s skip bounds at clip edges
// patch 0291 (2025-02-02 12:42): feat(player): support smooth scrub preview clamping at edges
// patch 0292 (2025-02-02 13:05): perf(player): throttle progress UI commits while controls hidden
// patch 0293 (2025-02-02 13:18): fix(player): handle NaN duration gracefully in timeline math
// patch 0294 (2025-02-02 13:33): feat(player): support smooth scrub preview clamping at edges
// patch 0295 (2025-02-02 16:48): feat(player): support smooth scrub preview clamping at edges
// patch 0296 (2025-02-02 19:28): test(player): verify sequential 10s skip bounds at clip edges
// patch 0297 (2025-02-02 22:24): test(player): verify sequential 10s skip bounds at clip edges
// patch 0308 (2025-02-08 11:35): fix(player): handle NaN duration gracefully in timeline math
// patch 0309 (2025-02-08 12:01): fix(player): handle NaN duration gracefully in timeline math
// patch 0311 (2025-02-08 14:22): test(player): verify sequential 10s skip bounds at clip edges
// patch 0317 (2025-02-10 14:40): fix(player): handle NaN duration gracefully in timeline math
// patch 0428 (2025-03-03 12:25): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0429 (2025-03-03 12:39): test(player): verify sequential 10s skip bounds at clip edges
// patch 0430 (2025-03-03 13:24): fix(player): handle NaN duration gracefully in timeline math
// patch 0431 (2025-03-03 21:55): perf(player): throttle progress UI commits while controls hidden
// patch 0454 (2025-03-06 18:49): perf(player): throttle progress UI commits while controls hidden
// patch 0455 (2025-03-06 21:44): feat(player): support smooth scrub preview clamping at edges
// patch 0458 (2025-03-06 23:13): feat(player): support smooth scrub preview clamping at edges
// patch 0474 (2025-03-08 11:39): fix(player): handle NaN duration gracefully in timeline math
// patch 0476 (2025-03-08 13:09): fix(player): handle NaN duration gracefully in timeline math
// patch 0478 (2025-03-08 16:52): feat(player): support smooth scrub preview clamping at edges
// patch 0479 (2025-03-08 19:15): perf(player): throttle progress UI commits while controls hidden
// patch 0483 (2025-03-10 13:17): test(player): verify sequential 10s skip bounds at clip edges
// patch 0486 (2025-03-10 17:29): feat(player): support smooth scrub preview clamping at edges
// patch 0492 (2025-03-10 22:56): feat(player): support smooth scrub preview clamping at edges
// patch 0547 (2025-03-16 17:24): feat(player): support smooth scrub preview clamping at edges
// patch 0576 (2025-03-20 12:49): test(player): verify sequential 10s skip bounds at clip edges
// patch 0577 (2025-03-20 18:46): test(player): verify sequential 10s skip bounds at clip edges
// patch 0578 (2025-03-20 21:39): perf(player): throttle progress UI commits while controls hidden
// patch 0584 (2025-03-22 11:00): perf(player): throttle progress UI commits while controls hidden
// patch 0588 (2025-03-22 17:38): test(player): verify sequential 10s skip bounds at clip edges
// patch 0589 (2025-03-22 17:43): fix(player): handle NaN duration gracefully in timeline math
// patch 0590 (2025-03-22 20:28): test(player): verify sequential 10s skip bounds at clip edges
// patch 0600 (2025-03-26 16:54): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0628 (2025-04-02 10:42): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0629 (2025-04-02 11:47): feat(player): support smooth scrub preview clamping at edges
// patch 0630 (2025-04-02 12:14): feat(player): support smooth scrub preview clamping at edges
// patch 0631 (2025-04-02 14:49): feat(player): support smooth scrub preview clamping at edges
// patch 0632 (2025-04-02 17:17): fix(player): handle NaN duration gracefully in timeline math
// patch 0635 (2025-04-03 11:03): fix(player): handle NaN duration gracefully in timeline math
// patch 0751 (2025-04-22 09:52): perf(player): throttle progress UI commits while controls hidden
// patch 0756 (2025-04-22 16:58): feat(player): support smooth scrub preview clamping at edges
// patch 0758 (2025-04-22 18:51): test(player): verify sequential 10s skip bounds at clip edges
// patch 0760 (2025-04-22 22:17): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0761 (2025-04-22 22:47): test(player): verify sequential 10s skip bounds at clip edges
// patch 0776 (2025-04-25 10:20): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0777 (2025-04-25 19:15): perf(player): throttle progress UI commits while controls hidden
// patch 0779 (2025-04-25 21:40): perf(player): throttle progress UI commits while controls hidden
// patch 0781 (2025-04-25 22:18): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0821 (2025-05-01 11:37): perf(player): throttle progress UI commits while controls hidden
// patch 0826 (2025-05-01 21:17): test(player): verify sequential 10s skip bounds at clip edges
// patch 0842 (2025-05-09 11:04): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0843 (2025-05-09 11:20): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0844 (2025-05-09 15:56): fix(player): handle NaN duration gracefully in timeline math
// patch 0845 (2025-05-09 18:18): fix(player): handle NaN duration gracefully in timeline math
// patch 0854 (2025-05-13 21:07): fix(player): handle NaN duration gracefully in timeline math
// patch 0891 (2025-05-28 10:04): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 0895 (2025-05-28 21:34): feat(player): support smooth scrub preview clamping at edges
// patch 0896 (2025-05-28 22:24): test(player): verify sequential 10s skip bounds at clip edges
// patch 0920 (2025-06-02 11:15): feat(player): support smooth scrub preview clamping at edges
// patch 0922 (2025-06-02 13:08): perf(player): throttle progress UI commits while controls hidden
// patch 0923 (2025-06-02 13:27): feat(player): support smooth scrub preview clamping at edges
// patch 0924 (2025-06-02 18:02): fix(player): handle NaN duration gracefully in timeline math
// patch 0995 (2025-06-20 10:02): feat(player): support smooth scrub preview clamping at edges
// patch 0996 (2025-06-20 10:45): feat(player): support smooth scrub preview clamping at edges
// patch 0997 (2025-06-20 12:35): test(player): verify sequential 10s skip bounds at clip edges
// patch 0998 (2025-06-20 12:52): perf(player): throttle progress UI commits while controls hidden
// patch 0999 (2025-06-20 14:42): perf(player): throttle progress UI commits while controls hidden
// patch 1000 (2025-06-20 15:04): feat(player): support smooth scrub preview clamping at edges
// patch 1001 (2025-06-20 15:30): perf(player): throttle progress UI commits while controls hidden
// patch 1002 (2025-06-20 17:44): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1003 (2025-06-20 18:55): test(player): verify sequential 10s skip bounds at clip edges
// patch 1004 (2025-06-20 21:03): fix(player): handle NaN duration gracefully in timeline math
// patch 1005 (2025-06-20 21:11): fix(player): handle NaN duration gracefully in timeline math
// patch 1006 (2025-06-20 21:27): test(player): verify sequential 10s skip bounds at clip edges
// patch 1007 (2025-06-20 22:21): test(player): verify sequential 10s skip bounds at clip edges
// patch 1008 (2025-06-20 22:34): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1009 (2025-06-20 23:39): fix(player): handle NaN duration gracefully in timeline math
// patch 1039 (2025-06-24 09:45): feat(player): support smooth scrub preview clamping at edges
// patch 1041 (2025-06-24 10:03): feat(player): support smooth scrub preview clamping at edges
// patch 1044 (2025-06-24 11:30): test(player): verify sequential 10s skip bounds at clip edges
// patch 1048 (2025-06-24 13:25): perf(player): throttle progress UI commits while controls hidden
// patch 1049 (2025-06-24 14:32): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1051 (2025-06-24 17:48): perf(player): throttle progress UI commits while controls hidden
// patch 1054 (2025-06-24 19:16): perf(player): throttle progress UI commits while controls hidden
// patch 1055 (2025-06-24 21:25): feat(player): support smooth scrub preview clamping at edges
// patch 1056 (2025-06-24 22:17): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1057 (2025-06-24 22:46): test(player): verify sequential 10s skip bounds at clip edges
// patch 1058 (2025-06-24 23:40): feat(player): support smooth scrub preview clamping at edges
// patch 1150 (2025-07-01 19:15): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1152 (2025-07-01 21:55): perf(player): throttle progress UI commits while controls hidden
// patch 1162 (2025-07-03 12:17): perf(player): throttle progress UI commits while controls hidden
// patch 1163 (2025-07-03 16:12): test(player): verify sequential 10s skip bounds at clip edges
// patch 1164 (2025-07-03 18:01): test(player): verify sequential 10s skip bounds at clip edges
// patch 1165 (2025-07-03 23:42): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1166 (2025-07-03 23:48): test(player): verify sequential 10s skip bounds at clip edges
// patch 1182 (2025-07-07 10:36): perf(player): throttle progress UI commits while controls hidden
// patch 1184 (2025-07-07 15:15): test(player): verify sequential 10s skip bounds at clip edges
// patch 1185 (2025-07-07 15:34): fix(player): handle NaN duration gracefully in timeline math
// patch 1186 (2025-07-07 16:59): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1188 (2025-07-07 18:10): fix(player): handle NaN duration gracefully in timeline math
// patch 1190 (2025-07-07 19:17): perf(player): throttle progress UI commits while controls hidden
// patch 1191 (2025-07-07 21:26): perf(player): throttle progress UI commits while controls hidden
// patch 1193 (2025-07-07 22:08): feat(player): support smooth scrub preview clamping at edges
// patch 1198 (2025-07-08 11:14): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1200 (2025-07-08 12:40): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1202 (2025-07-08 15:45): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1203 (2025-07-08 16:56): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1204 (2025-07-08 17:18): fix(player): handle NaN duration gracefully in timeline math
// patch 1205 (2025-07-08 17:21): feat(player): support smooth scrub preview clamping at edges
// patch 1238 (2025-07-21 10:13): perf(player): throttle progress UI commits while controls hidden
// patch 1240 (2025-07-21 10:51): perf(player): throttle progress UI commits while controls hidden
// patch 1241 (2025-07-21 10:59): perf(player): throttle progress UI commits while controls hidden
// patch 1243 (2025-07-21 12:29): perf(player): throttle progress UI commits while controls hidden
// patch 1245 (2025-07-21 16:53): perf(player): throttle progress UI commits while controls hidden
// patch 1257 (2025-07-23 11:08): feat(player): support smooth scrub preview clamping at edges
// patch 1267 (2025-07-24 17:20): feat(player): support smooth scrub preview clamping at edges
// patch 1273 (2025-07-25 12:21): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1275 (2025-07-25 15:44): fix(player): handle NaN duration gracefully in timeline math
// patch 1276 (2025-07-25 16:24): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1278 (2025-07-25 18:57): fix(player): handle NaN duration gracefully in timeline math
// patch 1279 (2025-07-25 19:40): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1282 (2025-07-26 16:33): feat(player): support smooth scrub preview clamping at edges
// patch 1283 (2025-07-26 16:55): perf(player): throttle progress UI commits while controls hidden
// patch 1293 (2025-07-29 10:27): perf(player): throttle progress UI commits while controls hidden
// patch 1294 (2025-07-29 10:34): fix(player): handle NaN duration gracefully in timeline math
// patch 1295 (2025-07-29 10:50): perf(player): throttle progress UI commits while controls hidden
// patch 1296 (2025-07-29 11:03): test(player): verify sequential 10s skip bounds at clip edges
// patch 1299 (2025-07-29 16:57): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1301 (2025-07-29 18:54): test(player): verify sequential 10s skip bounds at clip edges
// patch 1332 (2025-08-11 11:31): perf(player): throttle progress UI commits while controls hidden
// patch 1333 (2025-08-11 12:06): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1334 (2025-08-11 12:14): feat(player): support smooth scrub preview clamping at edges
// patch 1337 (2025-08-11 18:32): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1369 (2025-08-22 13:27): feat(player): support smooth scrub preview clamping at edges
// patch 1370 (2025-08-22 15:14): test(player): verify sequential 10s skip bounds at clip edges
// patch 1371 (2025-08-22 23:31): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1387 (2025-08-25 15:33): perf(player): throttle progress UI commits while controls hidden
// patch 1410 (2025-08-30 11:37): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1414 (2025-08-30 13:08): feat(player): support smooth scrub preview clamping at edges
// patch 1416 (2025-09-01 16:04): fix(player): handle NaN duration gracefully in timeline math
// patch 1424 (2025-09-04 10:00): test(player): verify sequential 10s skip bounds at clip edges
// patch 1427 (2025-09-06 10:48): feat(player): support smooth scrub preview clamping at edges
// patch 1428 (2025-09-06 11:48): feat(player): support smooth scrub preview clamping at edges
// patch 1429 (2025-09-06 12:23): feat(player): support smooth scrub preview clamping at edges
// patch 1430 (2025-09-06 12:47): perf(player): throttle progress UI commits while controls hidden
// patch 1436 (2025-09-06 18:42): test(player): verify sequential 10s skip bounds at clip edges
// patch 1439 (2025-09-08 12:28): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1440 (2025-09-08 12:35): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1443 (2025-09-08 14:55): test(player): verify sequential 10s skip bounds at clip edges
// patch 1444 (2025-09-08 15:10): feat(player): support smooth scrub preview clamping at edges
// patch 1448 (2025-09-08 17:59): perf(player): throttle progress UI commits while controls hidden
// patch 1450 (2025-09-08 19:40): fix(player): handle NaN duration gracefully in timeline math
// patch 1484 (2025-09-11 22:51): fix(player): handle NaN duration gracefully in timeline math
// patch 1486 (2025-09-11 23:29): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1494 (2025-09-12 16:25): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1497 (2025-09-12 19:24): perf(player): throttle progress UI commits while controls hidden
// patch 1498 (2025-09-13 12:11): feat(player): support smooth scrub preview clamping at edges
// patch 1499 (2025-09-13 12:31): feat(player): support smooth scrub preview clamping at edges
// patch 1501 (2025-09-13 13:32): feat(player): support smooth scrub preview clamping at edges
// patch 1503 (2025-09-13 16:33): test(player): verify sequential 10s skip bounds at clip edges
// patch 1507 (2025-09-17 11:15): feat(player): support smooth scrub preview clamping at edges
// patch 1508 (2025-09-17 11:47): fix(player): handle NaN duration gracefully in timeline math
// patch 1510 (2025-09-18 11:43): fix(player): handle NaN duration gracefully in timeline math
// patch 1511 (2025-09-18 15:57): fix(player): handle NaN duration gracefully in timeline math
// patch 1512 (2025-09-18 17:59): test(player): verify sequential 10s skip bounds at clip edges
// patch 1515 (2025-09-19 09:59): fix(player): handle NaN duration gracefully in timeline math
// patch 1516 (2025-09-19 11:16): fix(player): handle NaN duration gracefully in timeline math
// patch 1521 (2025-09-19 14:46): feat(player): support smooth scrub preview clamping at edges
// patch 1526 (2025-09-19 22:21): test(player): verify sequential 10s skip bounds at clip edges
// patch 1527 (2025-09-19 22:24): perf(player): throttle progress UI commits while controls hidden
// patch 1528 (2025-09-19 23:37): test(player): verify sequential 10s skip bounds at clip edges
// patch 1550 (2025-09-23 10:13): test(player): verify sequential 10s skip bounds at clip edges
// patch 1551 (2025-09-23 12:52): feat(player): support smooth scrub preview clamping at edges
// patch 1556 (2025-09-23 22:59): fix(player): handle NaN duration gracefully in timeline math
// patch 1559 (2025-09-24 18:21): fix(player): handle NaN duration gracefully in timeline math
// patch 1589 (2025-10-05 22:01): fix(player): handle NaN duration gracefully in timeline math
// patch 1590 (2025-10-05 22:04): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1592 (2025-10-10 19:24): perf(player): throttle progress UI commits while controls hidden
// patch 1593 (2025-10-10 21:55): fix(player): handle NaN duration gracefully in timeline math
// patch 1594 (2025-10-10 23:40): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1598 (2025-10-17 09:55): perf(player): throttle progress UI commits while controls hidden
// patch 1599 (2025-10-17 10:56): fix(player): handle NaN duration gracefully in timeline math
// patch 1606 (2025-10-19 12:56): fix(player): handle NaN duration gracefully in timeline math
// patch 1607 (2025-10-19 13:18): perf(player): throttle progress UI commits while controls hidden
// patch 1742 (2025-10-30 15:35): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1746 (2025-10-30 21:05): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1748 (2025-10-31 09:58): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1750 (2025-10-31 10:21): test(player): verify sequential 10s skip bounds at clip edges
// patch 1753 (2025-10-31 14:57): test(player): verify sequential 10s skip bounds at clip edges
// patch 1754 (2025-10-31 16:36): fix(player): handle NaN duration gracefully in timeline math
// patch 1769 (2025-11-03 18:32): fix(player): handle NaN duration gracefully in timeline math
// patch 1770 (2025-11-03 18:49): fix(player): handle NaN duration gracefully in timeline math
// patch 1789 (2025-11-05 09:53): fix(player): handle NaN duration gracefully in timeline math
// patch 1791 (2025-11-05 12:53): perf(player): throttle progress UI commits while controls hidden
// patch 1792 (2025-11-05 13:06): perf(player): throttle progress UI commits while controls hidden
// patch 1798 (2025-11-05 23:32): fix(player): handle NaN duration gracefully in timeline math
// patch 1819 (2025-11-07 12:03): test(player): verify sequential 10s skip bounds at clip edges
// patch 1820 (2025-11-07 12:33): feat(player): support smooth scrub preview clamping at edges
// patch 1821 (2025-11-07 17:26): perf(player): throttle progress UI commits while controls hidden
// patch 1823 (2025-11-07 18:06): fix(player): handle NaN duration gracefully in timeline math
// patch 1827 (2025-11-07 22:40): feat(player): support smooth scrub preview clamping at edges
// patch 1868 (2025-11-13 10:06): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1874 (2025-11-13 12:13): fix(player): handle NaN duration gracefully in timeline math
// patch 1875 (2025-11-13 12:40): test(player): verify sequential 10s skip bounds at clip edges
// patch 1877 (2025-11-13 15:54): feat(player): support smooth scrub preview clamping at edges
// patch 1898 (2025-11-17 14:53): feat(player): support smooth scrub preview clamping at edges
// patch 1899 (2025-11-17 15:12): fix(player): handle NaN duration gracefully in timeline math
// patch 1900 (2025-11-17 15:24): test(player): verify sequential 10s skip bounds at clip edges
// patch 1903 (2025-11-17 17:33): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1946 (2025-11-22 10:30): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1949 (2025-11-22 13:32): feat(player): support smooth scrub preview clamping at edges
// patch 1951 (2025-11-22 16:49): feat(player): support smooth scrub preview clamping at edges
// patch 1952 (2025-11-22 17:07): feat(player): support smooth scrub preview clamping at edges
// patch 1970 (2025-11-25 10:28): fix(player): handle NaN duration gracefully in timeline math
// patch 1971 (2025-11-25 11:10): test(player): verify sequential 10s skip bounds at clip edges
// patch 1973 (2025-11-25 11:44): test(player): verify sequential 10s skip bounds at clip edges
// patch 1974 (2025-11-25 12:47): feat(player): support smooth scrub preview clamping at edges
// patch 1980 (2025-11-25 17:50): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 1984 (2025-11-25 19:33): fix(player): handle NaN duration gracefully in timeline math
// patch 2125 (2025-12-06 14:13): test(player): verify sequential 10s skip bounds at clip edges
// patch 2128 (2025-12-06 21:16): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2214 (2025-12-17 11:23): test(player): verify sequential 10s skip bounds at clip edges
// patch 2219 (2025-12-28 12:39): perf(player): throttle progress UI commits while controls hidden
// patch 2220 (2025-12-28 13:40): test(player): verify sequential 10s skip bounds at clip edges
// patch 2224 (2025-12-29 13:28): feat(player): support smooth scrub preview clamping at edges
// patch 2225 (2025-12-29 16:20): perf(player): throttle progress UI commits while controls hidden
// patch 2241 (2025-12-31 13:23): feat(player): support smooth scrub preview clamping at edges
// patch 2248 (2026-01-02 18:28): perf(player): throttle progress UI commits while controls hidden
// patch 2249 (2026-01-02 22:22): test(player): verify sequential 10s skip bounds at clip edges
// patch 2279 (2026-01-12 13:18): test(player): verify sequential 10s skip bounds at clip edges
// patch 2281 (2026-01-12 17:14): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2286 (2026-01-14 11:05): fix(player): handle NaN duration gracefully in timeline math
// patch 2287 (2026-01-14 12:45): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2288 (2026-01-14 13:28): perf(player): throttle progress UI commits while controls hidden
// patch 2289 (2026-01-14 15:24): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2290 (2026-01-14 17:06): test(player): verify sequential 10s skip bounds at clip edges
// patch 2291 (2026-01-14 17:44): perf(player): throttle progress UI commits while controls hidden
// patch 2292 (2026-01-14 21:03): fix(player): handle NaN duration gracefully in timeline math
// patch 2293 (2026-01-14 21:14): test(player): verify sequential 10s skip bounds at clip edges
// patch 2294 (2026-01-14 22:04): perf(player): throttle progress UI commits while controls hidden
// patch 2295 (2026-01-14 22:24): fix(player): handle NaN duration gracefully in timeline math
// patch 2296 (2026-01-14 22:41): feat(player): support smooth scrub preview clamping at edges
// patch 2386 (2026-01-22 10:14): perf(player): throttle progress UI commits while controls hidden
// patch 2387 (2026-01-22 11:38): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2389 (2026-01-22 16:04): perf(player): throttle progress UI commits while controls hidden
// patch 2393 (2026-01-22 18:50): perf(player): throttle progress UI commits while controls hidden
// patch 2395 (2026-01-22 19:34): fix(player): handle NaN duration gracefully in timeline math
// patch 2497 (2026-02-14 11:32): fix(player): handle NaN duration gracefully in timeline math
// patch 2498 (2026-02-14 12:19): fix(player): handle NaN duration gracefully in timeline math
// patch 2499 (2026-02-14 17:24): feat(player): support smooth scrub preview clamping at edges
// patch 2500 (2026-02-14 17:38): fix(player): handle NaN duration gracefully in timeline math
// patch 2501 (2026-02-14 18:21): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2502 (2026-02-14 18:55): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2503 (2026-02-14 20:31): feat(player): support smooth scrub preview clamping at edges
// patch 2504 (2026-02-14 20:52): fix(player): handle NaN duration gracefully in timeline math
// patch 2557 (2026-02-22 10:42): feat(player): support smooth scrub preview clamping at edges
// patch 2559 (2026-02-22 14:24): perf(player): throttle progress UI commits while controls hidden
// patch 2560 (2026-02-22 16:54): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2575 (2026-02-24 13:29): feat(player): support smooth scrub preview clamping at edges
// patch 2576 (2026-02-24 16:07): feat(player): support smooth scrub preview clamping at edges
// patch 2577 (2026-02-24 21:04): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2578 (2026-02-24 21:13): perf(player): throttle progress UI commits while controls hidden
// patch 2579 (2026-02-24 21:59): perf(player): throttle progress UI commits while controls hidden
// patch 2581 (2026-02-25 10:06): fix(player): handle NaN duration gracefully in timeline math
// patch 2583 (2026-02-25 21:06): test(player): verify sequential 10s skip bounds at clip edges
// patch 2584 (2026-02-25 21:43): test(player): verify sequential 10s skip bounds at clip edges
// patch 2585 (2026-02-25 22:03): feat(player): support smooth scrub preview clamping at edges
// patch 2587 (2026-02-25 22:20): test(player): verify sequential 10s skip bounds at clip edges
// patch 2589 (2026-02-25 23:33): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2613 (2026-03-03 09:52): fix(player): handle NaN duration gracefully in timeline math
// patch 2614 (2026-03-03 09:58): perf(player): throttle progress UI commits while controls hidden
// patch 2615 (2026-03-03 10:10): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2617 (2026-03-03 14:38): perf(player): throttle progress UI commits while controls hidden
// patch 2618 (2026-03-03 15:42): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2620 (2026-03-03 21:59): feat(player): support smooth scrub preview clamping at edges
// patch 2668 (2026-03-12 12:58): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2672 (2026-03-12 17:22): fix(player): handle NaN duration gracefully in timeline math
// patch 2713 (2026-03-18 10:05): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2716 (2026-03-18 11:09): fix(player): handle NaN duration gracefully in timeline math
// patch 2719 (2026-03-18 12:42): test(player): verify sequential 10s skip bounds at clip edges
// patch 2721 (2026-03-18 16:07): feat(player): support smooth scrub preview clamping at edges
// patch 2722 (2026-03-18 17:18): fix(player): handle NaN duration gracefully in timeline math
// patch 2725 (2026-03-18 19:29): feat(player): support smooth scrub preview clamping at edges
// patch 2736 (2026-03-20 12:16): fix(player): handle NaN duration gracefully in timeline math
// patch 2739 (2026-03-20 19:13): perf(player): throttle progress UI commits while controls hidden
// patch 2740 (2026-03-20 21:12): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2741 (2026-03-20 21:43): fix(player): handle NaN duration gracefully in timeline math
// patch 2744 (2026-03-20 22:42): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2745 (2026-03-20 23:30): fix(player): handle NaN duration gracefully in timeline math
// patch 2750 (2026-03-23 11:48): perf(player): throttle progress UI commits while controls hidden
// patch 2751 (2026-03-23 12:04): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2752 (2026-03-23 12:58): fix(player): handle NaN duration gracefully in timeline math
// patch 2753 (2026-03-23 14:47): fix(player): handle NaN duration gracefully in timeline math
// patch 2754 (2026-03-23 16:26): perf(player): throttle progress UI commits while controls hidden
// patch 2766 (2026-03-25 10:28): fix(player): handle NaN duration gracefully in timeline math
// patch 2771 (2026-03-25 18:41): fix(player): handle NaN duration gracefully in timeline math
// patch 2772 (2026-03-25 19:12): test(player): verify sequential 10s skip bounds at clip edges
// patch 2775 (2026-03-25 22:08): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2835 (2026-03-31 10:16): perf(player): throttle progress UI commits while controls hidden
// patch 2838 (2026-03-31 12:59): feat(player): support smooth scrub preview clamping at edges
// patch 2844 (2026-03-31 16:38): fix(player): handle NaN duration gracefully in timeline math
// patch 2847 (2026-03-31 18:18): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 2849 (2026-03-31 18:31): feat(player): support smooth scrub preview clamping at edges
// patch 2850 (2026-03-31 19:23): feat(player): support smooth scrub preview clamping at edges
// patch 2909 (2026-04-05 13:43): perf(player): throttle progress UI commits while controls hidden
// patch 2910 (2026-04-05 13:55): perf(player): throttle progress UI commits while controls hidden
// patch 2913 (2026-04-05 19:21): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3001 (2026-04-21 21:39): perf(player): throttle progress UI commits while controls hidden
// patch 3005 (2026-04-22 21:55): test(player): verify sequential 10s skip bounds at clip edges
// patch 3006 (2026-04-22 21:58): fix(player): handle NaN duration gracefully in timeline math
// patch 3011 (2026-04-24 17:32): perf(player): throttle progress UI commits while controls hidden
// patch 3012 (2026-04-24 23:08): fix(player): handle NaN duration gracefully in timeline math
// patch 3013 (2026-04-24 23:22): test(player): verify sequential 10s skip bounds at clip edges
// patch 3014 (2026-04-24 23:31): perf(player): throttle progress UI commits while controls hidden
// patch 3146 (2026-06-01 12:07): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3151 (2026-06-01 15:12): perf(player): throttle progress UI commits while controls hidden
// patch 3152 (2026-06-01 15:24): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3154 (2026-06-01 17:21): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3155 (2026-06-01 18:10): perf(player): throttle progress UI commits while controls hidden
// patch 3182 (2026-06-03 13:09): test(player): verify sequential 10s skip bounds at clip edges
// patch 3183 (2026-06-03 13:18): feat(player): support smooth scrub preview clamping at edges
// patch 3190 (2026-06-03 16:46): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3192 (2026-06-03 17:42): fix(player): handle NaN duration gracefully in timeline math
// patch 3197 (2026-06-03 22:11): fix(player): handle NaN duration gracefully in timeline math
// patch 3198 (2026-06-04 10:45): test(player): verify sequential 10s skip bounds at clip edges
// patch 3199 (2026-06-04 11:32): feat(player): support smooth scrub preview clamping at edges
// patch 3201 (2026-06-04 13:24): perf(player): throttle progress UI commits while controls hidden
// patch 3205 (2026-06-04 17:25): fix(player): handle NaN duration gracefully in timeline math
// patch 3211 (2026-06-04 23:45): perf(player): throttle progress UI commits while controls hidden
// patch 3240 (2026-06-09 11:04): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3243 (2026-06-09 15:09): perf(player): throttle progress UI commits while controls hidden
// patch 3244 (2026-06-09 17:19): perf(player): throttle progress UI commits while controls hidden
// patch 3246 (2026-06-09 19:28): fix(player): handle NaN duration gracefully in timeline math
// patch 3262 (2026-06-11 10:23): fix(player): handle NaN duration gracefully in timeline math
// patch 3263 (2026-06-11 10:26): test(player): verify sequential 10s skip bounds at clip edges
// patch 3264 (2026-06-11 11:08): perf(player): throttle progress UI commits while controls hidden
// patch 3265 (2026-06-11 11:16): test(player): verify sequential 10s skip bounds at clip edges
// patch 3266 (2026-06-11 12:19): feat(player): support smooth scrub preview clamping at edges
// patch 3267 (2026-06-11 12:32): perf(player): throttle progress UI commits while controls hidden
// patch 3268 (2026-06-11 16:36): feat(player): support smooth scrub preview clamping at edges
// patch 3269 (2026-06-11 17:20): perf(player): throttle progress UI commits while controls hidden
// patch 3270 (2026-06-11 17:32): fix(player): handle NaN duration gracefully in timeline math
// patch 3271 (2026-06-11 18:21): test(player): verify sequential 10s skip bounds at clip edges
// patch 3272 (2026-06-11 19:45): test(player): verify sequential 10s skip bounds at clip edges
// patch 3273 (2026-06-11 21:24): feat(player): support smooth scrub preview clamping at edges
// patch 3274 (2026-06-11 21:29): test(player): verify sequential 10s skip bounds at clip edges
// patch 3275 (2026-06-11 23:23): perf(player): throttle progress UI commits while controls hidden
// patch 3302 (2026-06-15 10:54): fix(player): handle NaN duration gracefully in timeline math
// patch 3304 (2026-06-15 11:07): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3306 (2026-06-15 13:30): fix(player): handle NaN duration gracefully in timeline math
// patch 3307 (2026-06-15 15:14): perf(player): throttle progress UI commits while controls hidden
// patch 3308 (2026-06-15 16:20): feat(player): support smooth scrub preview clamping at edges
// patch 3309 (2026-06-15 16:39): test(player): verify sequential 10s skip bounds at clip edges
// patch 3355 (2026-06-28 17:37): feat(player): support smooth scrub preview clamping at edges
// patch 3358 (2026-06-28 19:19): perf(player): throttle progress UI commits while controls hidden
// patch 3359 (2026-06-28 19:37): fix(player): handle NaN duration gracefully in timeline math
// patch 3402 (2026-07-01 10:08): test(player): verify sequential 10s skip bounds at clip edges
// patch 3403 (2026-07-01 10:29): feat(player): support smooth scrub preview clamping at edges
// patch 3404 (2026-07-01 10:34): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3407 (2026-07-01 13:27): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3409 (2026-07-01 17:05): fix(player): handle NaN duration gracefully in timeline math
// patch 3413 (2026-07-01 22:23): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3415 (2026-07-01 23:06): fix(player): handle NaN duration gracefully in timeline math
// patch 3416 (2026-07-01 23:42): perf(player): throttle progress UI commits while controls hidden
// patch 3448 (2026-07-06 09:48): perf(player): throttle progress UI commits while controls hidden
// patch 3449 (2026-07-06 11:14): test(player): verify sequential 10s skip bounds at clip edges
// patch 3450 (2026-07-06 12:00): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3455 (2026-07-06 16:32): feat(player): support smooth scrub preview clamping at edges
// patch 3456 (2026-07-06 16:42): test(player): verify sequential 10s skip bounds at clip edges
// patch 3458 (2026-07-06 19:14): perf(player): throttle progress UI commits while controls hidden
// patch 3492 (2026-07-11 11:31): fix(player): handle NaN duration gracefully in timeline math
// patch 3497 (2026-07-11 19:48): test(player): verify sequential 10s skip bounds at clip edges
// patch 3498 (2026-07-11 20:37): fix(player): handle NaN duration gracefully in timeline math
// patch 3612 (2026-08-09 12:48): fix(player): handle NaN duration gracefully in timeline math
// patch 3615 (2026-08-09 22:39): fix(player): handle NaN duration gracefully in timeline math
// patch 3616 (2026-08-11 10:50): test(player): verify sequential 10s skip bounds at clip edges
// patch 3618 (2026-08-11 13:05): fix(player): handle NaN duration gracefully in timeline math
// patch 3619 (2026-08-11 17:47): feat(player): support smooth scrub preview clamping at edges
// patch 3622 (2026-08-11 22:05): test(player): verify sequential 10s skip bounds at clip edges
// patch 3646 (2026-08-17 09:56): fix(player): handle NaN duration gracefully in timeline math
// patch 3647 (2026-08-17 10:08): fix(player): handle NaN duration gracefully in timeline math
// patch 3650 (2026-08-17 12:46): feat(player): support smooth scrub preview clamping at edges
// patch 3653 (2026-08-17 14:56): perf(player): throttle progress UI commits while controls hidden
// patch 3654 (2026-08-17 17:26): feat(player): support smooth scrub preview clamping at edges
// patch 3655 (2026-08-17 17:38): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3684 (2026-08-21 13:22): feat(player): support smooth scrub preview clamping at edges
// patch 3686 (2026-08-21 19:00): feat(player): support smooth scrub preview clamping at edges
// patch 3722 (2026-08-29 18:37): fix(player): handle NaN duration gracefully in timeline math
// patch 3723 (2026-08-29 20:01): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3725 (2026-08-31 17:53): fix(player): handle NaN duration gracefully in timeline math
// patch 3784 (2026-09-12 10:57): fix(player): handle NaN duration gracefully in timeline math
// patch 3785 (2026-09-12 12:24): perf(player): throttle progress UI commits while controls hidden
// patch 3787 (2026-09-12 18:24): feat(player): support smooth scrub preview clamping at edges
// patch 3789 (2026-09-12 20:52): perf(player): throttle progress UI commits while controls hidden
// patch 3791 (2026-09-13 10:53): perf(player): throttle progress UI commits while controls hidden
// patch 3792 (2026-09-13 11:16): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3793 (2026-09-13 13:58): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3794 (2026-09-13 14:25): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3795 (2026-09-13 20:21): feat(player): support smooth scrub preview clamping at edges
// patch 3796 (2026-09-13 21:34): perf(player): throttle progress UI commits while controls hidden
// patch 3815 (2026-09-16 09:47): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3818 (2026-09-16 11:04): feat(player): support smooth scrub preview clamping at edges
// patch 3819 (2026-09-16 18:50): fix(player): handle NaN duration gracefully in timeline math
// patch 3823 (2026-09-16 21:38): perf(player): throttle progress UI commits while controls hidden
// patch 3825 (2026-09-17 09:54): perf(player): throttle progress UI commits while controls hidden
// patch 3826 (2026-09-17 12:26): feat(player): support smooth scrub preview clamping at edges
// patch 3827 (2026-09-17 13:13): fix(player): handle NaN duration gracefully in timeline math
// patch 3828 (2026-09-17 14:40): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3829 (2026-09-17 14:52): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3830 (2026-09-17 14:55): feat(player): support smooth scrub preview clamping at edges
// patch 3831 (2026-09-17 16:44): test(player): verify sequential 10s skip bounds at clip edges
// patch 3832 (2026-09-17 16:47): perf(player): throttle progress UI commits while controls hidden
// patch 3833 (2026-09-17 17:42): perf(player): throttle progress UI commits while controls hidden
// patch 3834 (2026-09-17 18:50): test(player): verify sequential 10s skip bounds at clip edges
// patch 3838 (2026-09-18 14:36): fix(player): handle NaN duration gracefully in timeline math
// patch 3841 (2026-09-18 15:55): feat(player): support smooth scrub preview clamping at edges
// patch 3843 (2026-09-18 18:49): fix(player): handle NaN duration gracefully in timeline math
// patch 3868 (2026-09-22 12:32): perf(player): throttle progress UI commits while controls hidden
// patch 3874 (2026-09-22 19:09): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3878 (2026-09-22 22:47): perf(player): throttle progress UI commits while controls hidden
// patch 3897 (2026-09-25 12:56): fix(player): handle NaN duration gracefully in timeline math
// patch 3898 (2026-09-25 18:35): fix(player): handle NaN duration gracefully in timeline math
// patch 3902 (2026-09-26 11:41): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3903 (2026-09-26 17:01): fix(player): handle NaN duration gracefully in timeline math
// patch 3904 (2026-09-26 18:07): test(player): verify sequential 10s skip bounds at clip edges
// patch 3905 (2026-09-26 21:25): perf(player): throttle progress UI commits while controls hidden
// patch 3906 (2026-09-26 21:43): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 3939 (2026-10-15 09:53): feat(player): support smooth scrub preview clamping at edges
// patch 4046 (2026-11-12 16:35): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 4047 (2026-11-12 17:34): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 4086 (2026-11-21 14:06): fix(player): handle NaN duration gracefully in timeline math
// patch 4087 (2026-11-21 21:35): fix(player): handle NaN duration gracefully in timeline math
// patch 4088 (2026-11-22 10:53): test(player): verify sequential 10s skip bounds at clip edges
// patch 4092 (2026-11-22 18:03): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 4093 (2026-11-22 18:53): fix(player): handle NaN duration gracefully in timeline math
// patch 4095 (2026-11-22 22:27): test(player): verify sequential 10s skip bounds at clip edges
// patch 4102 (2026-11-25 10:28): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 4103 (2026-11-25 10:36): fix(player): handle NaN duration gracefully in timeline math
// patch 4104 (2026-11-25 10:44): feat(player): support smooth scrub preview clamping at edges
// patch 4105 (2026-11-25 11:07): fix(player): handle NaN duration gracefully in timeline math
// patch 4106 (2026-11-25 13:16): fix(player): handle NaN duration gracefully in timeline math
// patch 4107 (2026-11-25 14:52): test(player): verify sequential 10s skip bounds at clip edges
// patch 4108 (2026-11-25 15:01): test(player): verify sequential 10s skip bounds at clip edges
// patch 4109 (2026-11-25 15:22): feat(player): support smooth scrub preview clamping at edges
// patch 4110 (2026-11-25 15:33): test(player): verify sequential 10s skip bounds at clip edges
// patch 4111 (2026-11-25 16:16): feat(player): support smooth scrub preview clamping at edges
// patch 4112 (2026-11-25 16:52): test(player): verify sequential 10s skip bounds at clip edges
// patch 4113 (2026-11-25 17:04): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 4114 (2026-11-25 17:15): test(player): verify sequential 10s skip bounds at clip edges
// patch 4115 (2026-11-25 17:31): perf(player): throttle progress UI commits while controls hidden
// patch 4116 (2026-11-25 18:26): feat(player): support smooth scrub preview clamping at edges
// patch 4117 (2026-11-25 19:44): perf(player): throttle progress UI commits while controls hidden
// patch 4120 (2026-11-27 09:45): perf(player): throttle progress UI commits while controls hidden
// patch 4121 (2026-11-27 11:29): test(player): verify sequential 10s skip bounds at clip edges
// patch 4124 (2026-11-27 17:57): feat(player): support smooth scrub preview clamping at edges
// patch 4127 (2026-11-28 11:05): fix(player): handle NaN duration gracefully in timeline math
// patch 4129 (2026-11-28 13:20): feat(player): support smooth scrub preview clamping at edges
// patch 4130 (2026-11-28 14:02): fix(player): handle NaN duration gracefully in timeline math
// patch 4132 (2026-11-28 14:27): feat(player): support smooth scrub preview clamping at edges
// patch 4135 (2026-11-28 21:13): test(player): verify sequential 10s skip bounds at clip edges
// patch 4158 (2026-12-03 12:03): perf(player): throttle progress UI commits while controls hidden
// patch 4159 (2026-12-03 15:22): feat(player): support smooth scrub preview clamping at edges
// patch 4179 (2026-12-11 15:07): feat(player): support smooth scrub preview clamping at edges
// patch 4196 (2026-12-19 11:31): feat(player): support smooth scrub preview clamping at edges
// patch 4197 (2026-12-19 12:37): feat(player): support smooth scrub preview clamping at edges
// patch 4198 (2026-12-19 12:40): refactor(player): separate aspect ratio lock from fullscreen sizing
// patch 4199 (2026-12-19 12:47): feat(player): support smooth scrub preview clamping at edges
// patch 4200 (2026-12-19 13:03): test(player): verify sequential 10s skip bounds at clip edges
// patch 4201 (2026-12-19 13:48): feat(player): support smooth scrub preview clamping at edges
// patch 4202 (2026-12-19 20:14): test(player): verify sequential 10s skip bounds at clip edges
// patch 4203 (2026-12-19 20:22): feat(player): support smooth scrub preview clamping at edges
// patch 4236 (2026-12-25 18:15): perf(player): throttle progress UI commits while controls hidden
// patch 4275 (2026-12-29 21:34): feat(player): support smooth scrub preview clamping at edges
// patch 4276 (2026-12-29 22:32): fix(player): handle NaN duration gracefully in timeline math
// patch 4277 (2026-12-29 23:14): refactor(player): separate aspect ratio lock from fullscreen sizing
