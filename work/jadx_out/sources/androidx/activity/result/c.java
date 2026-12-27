package androidx.activity.result;

import android.content.Intent;
import androidx.fragment.app.x;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class c extends e5.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4817k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f4818l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f4819m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ e2.e f4820n;

    public /* synthetic */ c(f fVar, String str, e2.e eVar, int i6) {
        this.f4817k = i6;
        this.f4819m = fVar;
        this.f4818l = str;
        this.f4820n = eVar;
    }

    public final void Y(Intent intent) {
        switch (this.f4817k) {
            case 0:
                f fVar = this.f4819m;
                HashMap hashMap = fVar.f4827c;
                String str = this.f4818l;
                Integer num = (Integer) hashMap.get(str);
                x xVar = (x) this.f4820n;
                if (num != null) {
                    fVar.e.add(str);
                    try {
                        fVar.b(num.intValue(), xVar, intent);
                        return;
                    } catch (Exception e) {
                        fVar.e.remove(str);
                        throw e;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + xVar + " and input " + intent + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            default:
                f fVar2 = this.f4819m;
                HashMap hashMap2 = fVar2.f4827c;
                String str2 = this.f4818l;
                Integer num2 = (Integer) hashMap2.get(str2);
                e2.e eVar = this.f4820n;
                if (num2 != null) {
                    fVar2.e.add(str2);
                    try {
                        fVar2.b(num2.intValue(), eVar, intent);
                        return;
                    } catch (Exception e4) {
                        fVar2.e.remove(str2);
                        throw e4;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + eVar + " and input " + intent + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }
    }
}
