# Polish / next-steps

Concrete items worth addressing after the folder refactor is in place. Each can ship on its own.

1. Remove debug println in `portfolio/Portfolio.applyEvent` — currently prints the dirty price on every event. Noisy in normal runs and will pollute any tests we add.
2. Replace `int buySell` (0/1) in `model/TradeEvent` with a `Side` enum (BUY/SELL) in `model/`. String-to-enum parsing moves into the enum itself. Makes `sign = side == BUY ? 1 : -1` readable without needing the `// 0 for buy…` comment.
3. Replace `ArrayList<Double>` of size 2 in `Portfolio.bondPrices` with a small record `PriceSnap(double clean, double dirty)`. Also drop the double-brace `new ArrayList<Double>() {{ add(...); }}` pattern — it captures an outer reference and is considered an anti-pattern.
4. Document the mark-to-latest-trade semantics of `Portfolio.applyEvent` with one comment line — the whole bond position is repriced to the most recent trade's dirty price (deliberate, but non-obvious from the code).
5. Add JUnit 5 dependency + unit tests under `src/test/java`:
   - `PortfolioTest` — accrued interest formula, dirty-price = clean + AI, weighted-price aggregation.
   - `PortfolioTrackerTest` — a single event shows up in trader / desk / bond slices.
   - `StateHistoryTest` — `getStateAt(unknown)` throws; `getStateAt(known)` returns the stored snapshot.
   Run with `mvn test`.
6. Swap the O(n²) history build in `Main` for O(n) by giving `Portfolio` / `PortfolioTracker` a `copy()` method. `Main` would then mutate one tracker and snapshot-by-copy per event. Only worth doing if event counts grow past ~10k.
7. Friendlier CSV errors — `BondCsvReader` / `EventCsvReader` should wrap parse failures with the offending line number and raw line content in the exception message.
8. `help` command in `QueryEngine` — re-print the command list on demand (today it only shows at startup; users will forget it).
