package L;

import android.util.Base64;
import java.util.List;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f2018a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2019b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2020c;

    /* renamed from: d, reason: collision with root package name */
    public final List f2021d;
    public final String e;

    public d(String str, String str2, String str3, List list) {
        str.getClass();
        this.f2018a = str;
        str2.getClass();
        this.f2019b = str2;
        this.f2020c = str3;
        list.getClass();
        this.f2021d = list;
        this.e = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f2018a + ", mProviderPackage: " + this.f2019b + ", mQuery: " + this.f2020c + ", mCertificates:");
        int i6 = 0;
        while (true) {
            List list = this.f2021d;
            if (i6 < list.size()) {
                sb.append(" [");
                List list2 = (List) list.get(i6);
                for (int i7 = 0; i7 < list2.size(); i7++) {
                    sb.append(" \"");
                    sb.append(Base64.encodeToString((byte[]) list2.get(i7), 0));
                    sb.append("\"");
                }
                sb.append(" ]");
                i6++;
            } else {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
        }
    }
}
