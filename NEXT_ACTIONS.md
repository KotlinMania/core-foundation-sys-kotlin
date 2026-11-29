# Immediate Actions - High-Value Files

Based on AST analysis, here are the concrete next steps.

## Summary

- **Files Present:** 39/40 (97.5%)
- **Function parity:** 14/15 matched (target 26) — 93.3%
- **Class/type parity:** 266/267 matched (target 278) — 99.6%
- **Combined symbol parity:** 280/282 matched (target 304) — 99.3%
- **Average inline-code cosine:** 0.91 (function body across 39 matched files)
- **Average documentation cosine:** 0.00 (doc text across 39 matched files)
- **Cheat-zeroed Files:** 0
- **Critical Issues:** 5 files with <0.60 function similarity
- **Needs Review:** 0 files with 0.60-0.84 function similarity
- **Excellent:** 34 files with >=0.85 function similarity

## Priority 1: Fix Incomplete High-Dependency Files

No incomplete high-dependency files detected.

## Priority 2: Port Missing High-Value Files

Critical missing files (>10 dependencies):

No missing high-value files detected.

## Detailed Work Items

Every matched file is listed below with function and type symbol parity.

### 1. base

- **Target:** `base.Base`
- **Similarity:** 0.20
- **Dependents:** 0
- **Priority Score:** 14108.0
- **Functions:** 5/6 matched (target 17)
- **Missing functions:** `from_void_ptr`
- **Types:** 35/35 matched (target 42)
- **Missing types:** _none_

### 2. uuid

- **Target:** `uuid.Uuid`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 10300.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 2/3 matched (target 2)
- **Missing types:** `CFUUIDBytes`

### 3. xml_node

- **Target:** `xmlnode.XmlNode`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 1600.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 16/16 matched
- **Missing types:** _none_

### 4. runloop

- **Target:** `runloop.Runloop`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 1500.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 15/15 matched
- **Missing types:** _none_

### 5. xml_parser

- **Target:** `xmlparser.XmlParser`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 1400.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 14/14 matched
- **Missing types:** _none_

### 6. stream

- **Target:** `stream.Stream`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 1200.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 12/12 matched (target 13)
- **Missing types:** _none_

### 7. dictionary

- **Target:** `dictionary.Dictionary`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 1100.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 11/11 matched
- **Missing types:** _none_

### 8. set

- **Target:** `set.Set`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 1000.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 10/10 matched
- **Missing types:** _none_

### 9. bag

- **Target:** `bag.Bag`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 1000.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 10/10 matched
- **Missing types:** _none_

### 10. array

- **Target:** `array.Array`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 900.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 9/9 matched
- **Missing types:** _none_

### 11. url

- **Target:** `url.Urls`
- **Similarity:** 0.12
- **Dependents:** 0
- **Priority Score:** 808.8
- **Functions:** 1/1 matched
- **Missing functions:** _none_
- **Types:** 7/7 matched (target 8)
- **Missing types:** _none_
- **Tests:** 1/1 matched

### 12. bundle

- **Target:** `bundle.Bundle`
- **Similarity:** 0.50
- **Dependents:** 0
- **Priority Score:** 805.0
- **Functions:** 4/4 matched
- **Missing functions:** _none_
- **Types:** 4/4 matched
- **Missing types:** _none_

### 13. socket

- **Target:** `socket.Socket`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 800.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 8/8 matched
- **Missing types:** _none_

### 14. tree

- **Target:** `tree.Tree`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 700.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 7/7 matched
- **Missing types:** _none_

### 15. number_formatter

- **Target:** `numberformatter.NumberFormatter`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 700.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 7/7 matched
- **Missing types:** _none_

### 16. plugin

- **Target:** `plugin.PlugIn`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 700.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 7/7 matched
- **Missing types:** _none_

### 17. string

- **Target:** `string.Strings`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 700.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 7/7 matched
- **Missing types:** _none_

### 18. number

- **Target:** `number.Numbers`
- **Similarity:** 0.13
- **Dependents:** 0
- **Priority Score:** 608.7
- **Functions:** 1/1 matched
- **Missing functions:** _none_
- **Types:** 5/5 matched (target 6)
- **Missing types:** _none_
- **Tests:** 1/1 matched

### 19. user_notification

- **Target:** `usernotification.UserNotification`
- **Similarity:** 0.37
- **Dependents:** 0
- **Priority Score:** 606.3
- **Functions:** 3/3 matched
- **Missing functions:** _none_
- **Types:** 3/3 matched
- **Missing types:** _none_

### 20. locale

- **Target:** `locale.Locale`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 600.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 6/6 matched
- **Missing types:** _none_

### 21. notification_center

- **Target:** `notificationcenter.NotificationCenter`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 500.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 5/5 matched
- **Missing types:** _none_

### 22. mach_port

- **Target:** `machport.MachPort`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 500.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 5/5 matched
- **Missing types:** _none_

### 23. binary_heap

- **Target:** `binaryheap.BinaryHeap`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 500.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 5/5 matched
- **Missing types:** _none_

### 24. messageport

- **Target:** `messageport.MessagePort`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 500.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 5/5 matched
- **Missing types:** _none_

### 25. date_formatter

- **Target:** `dateformatter.DateFormatter`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 500.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 5/5 matched
- **Missing types:** _none_

### 26. filedescriptor

- **Target:** `filedescriptor.FileDescriptor`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 500.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 5/5 matched
- **Missing types:** _none_

### 27. bit_vector

- **Target:** `bitvector.BitVector`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 400.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 4/4 matched
- **Missing types:** _none_

### 28. characterset

- **Target:** `characterset.Characterset`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 400.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 4/4 matched
- **Missing types:** _none_

### 29. url_enumerator

- **Target:** `urlenumerator.UrlEnumerator`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 400.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 4/4 matched
- **Missing types:** _none_

### 30. date

- **Target:** `date.Dates`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 400.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 4/4 matched
- **Missing types:** _none_

### 31. data

- **Target:** `data.Data`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 400.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 4/4 matched
- **Missing types:** _none_

### 32. timezone

- **Target:** `timezone.Timezone`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 300.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 3/3 matched
- **Missing types:** _none_

### 33. error

- **Target:** `error.Errors`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 300.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 3/3 matched (target 5)
- **Missing types:** _none_

### 34. propertylist

- **Target:** `propertylist.PropertyList`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 300.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 3/3 matched
- **Missing types:** _none_

### 35. file_security

- **Target:** `filesecurity.FileSecurity`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 300.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 3/3 matched
- **Missing types:** _none_

### 36. string_tokenizer

- **Target:** `stringtokenizer.StringTokenizer`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 300.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 3/3 matched
- **Missing types:** _none_

### 37. attributed_string

- **Target:** `attributedstring.AttributedString`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 300.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 3/3 matched
- **Missing types:** _none_

### 38. calendar

- **Target:** `calendar.Calendar`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 300.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 3/3 matched
- **Missing types:** _none_

### 39. preferences

- **Target:** `preferences.Preferences`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 0.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 0/0 matched
- **Missing types:** _none_

## Success Criteria

For each file to be considered "complete":
- **Similarity ≥ 0.85** (Excellent threshold)
- All public APIs ported
- All tests ported
- Documentation ported
- port-lint header present

## Reexport / Wiring Modules

These files match `reexport_modules` patterns in `.ast_distance_config.json`. They are filtered out of
normal priority and missing-file ladders because they are wiring
modules, not direct logic ports. Consult them for call-site routing;
do not treat them as the next implementation target by default.

### Missing

| Source | Expected target | Deps | Source path | Expected path |
|--------|-----------------|------|-------------|---------------|
| `lib` | `Lib` | 0 | `lib.rs` | `Lib.kt` |

