package g1;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* renamed from: g1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1757f implements X0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21446a;

    /* renamed from: b, reason: collision with root package name */
    public final p f21447b;

    public /* synthetic */ C1757f(p pVar, int i6) {
        this.f21446a = i6;
        this.f21447b = pVar;
    }

    @Override // X0.k
    public final Z0.z a(Object obj, int i6, int i7, X0.i iVar) {
        switch (this.f21446a) {
            case 0:
                p pVar = this.f21447b;
                return pVar.a(new g2.e((ByteBuffer) obj, pVar.f21471d, pVar.f21470c, 23), i6, i7, iVar, p.f21466k);
            default:
                p pVar2 = this.f21447b;
                return pVar2.a(new g2.e((ParcelFileDescriptor) obj, pVar2.f21471d, pVar2.f21470c), i6, i7, iVar, p.f21466k);
        }
    }

    @Override // X0.k
    public final boolean b(Object obj, X0.i iVar) {
        switch (this.f21446a) {
            case 0:
                this.f21447b.getClass();
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                if (((!"HUAWEI".equalsIgnoreCase(str) && !"HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT)) {
                    return true;
                }
                return false;
        }
    }
}
