package I3;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.luutinhit.launcherios.activity.ProtectAppsActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements DialogInterface.OnDismissListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1719k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f1720l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1721m;

    public /* synthetic */ o(KeyEvent.Callback callback, Object obj, int i6) {
        this.f1719k = i6;
        this.f1720l = callback;
        this.f1721m = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        View view;
        Object obj = this.f1721m;
        KeyEvent.Callback callback = this.f1720l;
        switch (this.f1719k) {
            case 0:
                com.bumptech.glide.d.y((AppCompatEditText) callback);
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                int i6 = ProtectAppsActivity.f19895e0;
                androidx.appcompat.app.h hVar = (androidx.appcompat.app.h) callback;
                if (hVar.getCurrentFocus() != null) {
                    view = hVar.getCurrentFocus();
                } else {
                    view = (View) obj;
                }
                com.bumptech.glide.d.y(view);
                return;
        }
    }
}
