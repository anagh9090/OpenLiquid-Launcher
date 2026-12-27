package d4;

/* loaded from: classes.dex */
public final class b extends RuntimeException {

    /* renamed from: k, reason: collision with root package name */
    public final int f21120k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(int i6, String str, String str2) {
        super(r0.toString());
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" HTTP ");
        sb.append(i6);
        if (str != null && !str.isEmpty()) {
            str3 = " ".concat(str);
        } else {
            str3 = "";
        }
        sb.append(str3);
        this.f21120k = i6;
    }
}
