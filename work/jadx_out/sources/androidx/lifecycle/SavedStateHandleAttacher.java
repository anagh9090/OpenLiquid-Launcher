package androidx.lifecycle;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements p {

    /* renamed from: k, reason: collision with root package name */
    public final H f6271k;

    public SavedStateHandleAttacher(H h6) {
        this.f6271k = h6;
    }

    @Override // androidx.lifecycle.p
    public final void a(r rVar, EnumC0209l enumC0209l) {
        if (enumC0209l == EnumC0209l.ON_CREATE) {
            rVar.u().f(this);
            H h6 = this.f6271k;
            if (!h6.f6256b) {
                Bundle c6 = h6.f6255a.c("androidx.lifecycle.internal.SavedStateHandlesProvider");
                Bundle bundle = new Bundle();
                Bundle bundle2 = h6.f6257c;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                if (c6 != null) {
                    bundle.putAll(c6);
                }
                h6.f6257c = bundle;
                h6.f6256b = true;
                return;
            }
            return;
        }
        throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0209l).toString());
    }
}
