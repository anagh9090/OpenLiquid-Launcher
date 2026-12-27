package T1;

import W1.w;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l;

/* loaded from: classes.dex */
public class k extends DialogInterfaceOnCancelListenerC0195l {

    /* renamed from: q0, reason: collision with root package name */
    public AlertDialog f3197q0;

    /* renamed from: r0, reason: collision with root package name */
    public DialogInterface.OnCancelListener f3198r0;

    /* renamed from: s0, reason: collision with root package name */
    public AlertDialog f3199s0;

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l
    public final Dialog U() {
        AlertDialog alertDialog = this.f3197q0;
        if (alertDialog == null) {
            this.f6150h0 = false;
            if (this.f3199s0 == null) {
                Context m5 = m();
                w.e(m5);
                this.f3199s0 = new AlertDialog.Builder(m5).create();
            }
            return this.f3199s0;
        }
        return alertDialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f3198r0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
