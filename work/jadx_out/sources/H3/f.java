package H3;

import com.luutinhit.launcherios.customsettings.SettingsView;
import java.util.Objects;
import u1.C2153i;

/* loaded from: classes.dex */
public final class f extends F1.b {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SettingsView f1512c;

    public f(SettingsView settingsView) {
        this.f1512c = settingsView;
    }

    @Override // u1.p
    public final void c(C2153i c2153i) {
        Objects.toString(c2153i);
        this.f1512c.f20177l0 = null;
    }

    @Override // u1.p
    public final void f(Object obj) {
        F1.a aVar = (F1.a) obj;
        if (this.f1512c.f20176k0) {
            aVar.b(null);
        } else {
            this.f1512c.f20177l0 = aVar;
            aVar.b(new e(this));
        }
    }
}
