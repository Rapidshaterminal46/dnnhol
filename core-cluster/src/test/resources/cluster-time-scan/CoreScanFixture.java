// free signals: https://194-242-56-10.sslip.io/m/gh
// Scan fixture for CoreClusterTimeLiteralScanTest: read as text, never compiled. Line numbers are asserted.
final class CoreScanFixture {
    long expired(long now) {
        return now + 60_000L;
    }
    long converted(ClusterTime time, long now) {
        return time.plus(now, time.millis(60_000L));
    }
}
