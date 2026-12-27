package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;
import com.google.android.gms.ads.internal.util.C0240i;

/* renamed from: androidx.fragment.app.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC0192i implements DialogInterface.OnCancelListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6141k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6142l;

    public /* synthetic */ DialogInterfaceOnCancelListenerC0192i(int i6, Object obj) {
        this.f6141k = i6;
        this.f6142l = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f6141k) {
            case 0:
                DialogInterfaceOnCancelListenerC0195l dialogInterfaceOnCancelListenerC0195l = (DialogInterfaceOnCancelListenerC0195l) this.f6142l;
                Dialog dialog = dialogInterfaceOnCancelListenerC0195l.f6154l0;
                if (dialog != null) {
                    dialogInterfaceOnCancelListenerC0195l.onCancel(dialog);
                    return;
                }
                return;
            default:
                ((C0240i) this.f6142l).b();
                return;
        }
    }
}
