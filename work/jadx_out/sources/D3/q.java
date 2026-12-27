package D3;

import com.google.android.gms.internal.ads.Up;
import java.util.Objects;

/* loaded from: classes.dex */
public final class q extends Up {

    /* renamed from: a, reason: collision with root package name */
    public final String f945a;

    /* renamed from: b, reason: collision with root package name */
    public final String f946b;

    /* renamed from: c, reason: collision with root package name */
    public final String f947c;

    /* renamed from: d, reason: collision with root package name */
    public final int f948d;

    public q(String str, String str2, String str3, int i6) {
        this.f945a = str;
        this.f946b = str2;
        this.f947c = str3;
        this.f948d = i6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f948d == qVar.f948d && Objects.equals(this.f945a, qVar.f945a) && Objects.equals(this.f946b, qVar.f946b) && Objects.equals(this.f947c, qVar.f947c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f947c) + ((Objects.hashCode(this.f946b) + ((Objects.hashCode(this.f945a) + (this.f948d * 31)) * 31)) * 31);
    }

    public final String toString() {
        return this.f946b;
    }
}
