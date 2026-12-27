package I0;

/* loaded from: classes.dex */
public final class l extends b {
    @Override // I0.c
    public final boolean b() {
        if (super.b() && e5.b.A("MULTI_PROCESS")) {
            int i6 = H0.c.f1434a;
            if (m.f1539b.b()) {
                return n.f1542a.getStatics().isMultiProcessEnabled();
            }
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        return false;
    }
}
