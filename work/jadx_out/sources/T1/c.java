package T1;

import W1.w;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* loaded from: classes.dex */
public class c extends DialogFragment {

    /* renamed from: k, reason: collision with root package name */
    public AlertDialog f3180k;

    /* renamed from: l, reason: collision with root package name */
    public DialogInterface.OnCancelListener f3181l;

    /* renamed from: m, reason: collision with root package name */
    public AlertDialog f3182m;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f3181l;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f3180k;
        if (alertDialog == null) {
            setShowsDialog(false);
            if (this.f3182m == null) {
                Activity activity = getActivity();
                w.e(activity);
                this.f3182m = new AlertDialog.Builder(activity).create();
            }
            return this.f3182m;
        }
        return alertDialog;
    }
}
