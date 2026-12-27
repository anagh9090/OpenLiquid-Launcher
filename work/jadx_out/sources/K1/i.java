package K1;

import B1.G0;
import com.google.android.gms.internal.ads.Ct;
import com.google.android.gms.internal.ads.EnumC1117q6;
import com.google.android.gms.internal.ads.InterfaceC1474yC;
import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes.dex */
public final class i implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1946a;

    /* renamed from: b, reason: collision with root package name */
    public final G0 f1947b;

    public /* synthetic */ i(G0 g02, int i6) {
        this.f1946a = i6;
        this.f1947b = g02;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        char c6;
        switch (this.f1946a) {
            case 0:
                String str = this.f1947b.f316a;
                switch (str.hashCode()) {
                    case -1999289321:
                        if (str.equals("NATIVE")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1372958932:
                        if (str.equals("INTERSTITIAL")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 543046670:
                        if (str.equals("REWARDED")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1951953708:
                        if (str.equals("BANNER")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    default:
                        c6 = 65535;
                        break;
                }
                if (c6 != 0) {
                    if (c6 != 1) {
                        if (c6 != 2) {
                            if (c6 != 3) {
                                return EnumC1117q6.AD_INITIATER_UNSPECIFIED;
                            }
                            return EnumC1117q6.REWARD_BASED_VIDEO_AD;
                        }
                        return EnumC1117q6.AD_LOADER;
                    }
                    return EnumC1117q6.INTERSTITIAL;
                }
                return EnumC1117q6.BANNER;
            case 1:
                String lowerCase = this.f1947b.f316a.toLowerCase(Locale.ROOT);
                Ct.C(lowerCase);
                return lowerCase;
            default:
                G0 g02 = this.f1947b;
                g02.getClass();
                HashSet hashSet = new HashSet();
                hashSet.add(g02.f316a.toLowerCase(Locale.ROOT));
                return hashSet;
        }
    }
}
