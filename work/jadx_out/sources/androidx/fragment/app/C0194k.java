package androidx.fragment.app;

import android.app.Dialog;
import android.view.View;

/* renamed from: androidx.fragment.app.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0194k extends r {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0196m f6144k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0195l f6145l;

    public C0194k(DialogInterfaceOnCancelListenerC0195l dialogInterfaceOnCancelListenerC0195l, C0196m c0196m) {
        this.f6145l = dialogInterfaceOnCancelListenerC0195l;
        this.f6144k = c0196m;
    }

    @Override // androidx.fragment.app.r
    public final View c(int i6) {
        C0196m c0196m = this.f6144k;
        if (c0196m.d()) {
            return c0196m.c(i6);
        }
        Dialog dialog = this.f6145l.f6154l0;
        if (dialog != null) {
            return dialog.findViewById(i6);
        }
        return null;
    }

    @Override // androidx.fragment.app.r
    public final boolean d() {
        if (!this.f6144k.d() && !this.f6145l.f6158p0) {
            return false;
        }
        return true;
    }
}
