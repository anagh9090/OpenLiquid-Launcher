package B1;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.P7;
import java.util.Map;

/* renamed from: B1.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0016f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f403a;

    /* renamed from: b, reason: collision with root package name */
    public String f404b;

    public C0016f0(int i6) {
        this.f403a = i6;
        switch (i6) {
            case 2:
                this.f404b = (String) P7.f9695a.t();
                return;
            default:
                return;
        }
    }

    public String a(Map map) {
        Uri.Builder buildUpon = Uri.parse(this.f404b).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return buildUpon.build().toString();
    }

    public String toString() {
        switch (this.f403a) {
            case 0:
                return this.f404b;
            case 3:
                return "<" + this.f404b + '>';
            default:
                return super.toString();
        }
    }

    public C0016f0(InterfaceC0014e0 interfaceC0014e0) {
        String str;
        this.f403a = 0;
        try {
            str = interfaceC0014e0.a();
        } catch (RemoteException unused) {
            E1.k.f();
            str = null;
        }
        this.f404b = str;
    }

    public C0016f0(String str) {
        this.f403a = 3;
        this.f404b = str;
    }
}
