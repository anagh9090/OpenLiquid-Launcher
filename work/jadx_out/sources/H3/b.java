package H3;

import I3.j;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.m;
import com.bumptech.glide.o;
import com.luutinhit.launcher6.appslibrary.y;
import com.luutinhit.launcherios.MainActivity;
import com.luutinhit.launcherios.customsettings.SettingsView;
import w3.d0;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements DialogInterface.OnDismissListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1504k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1505l;

    public /* synthetic */ b(int i6, Object obj) {
        this.f1504k = i6;
        this.f1505l = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Context applicationContext;
        Object obj = this.f1505l;
        switch (this.f1504k) {
            case 0:
                int i6 = SettingsView.f20171m0;
                AppCompatImageView appCompatImageView = (AppCompatImageView) obj;
                if (appCompatImageView != null && appCompatImageView.getContext() != null && (applicationContext = appCompatImageView.getContext().getApplicationContext()) != null) {
                    o c6 = com.bumptech.glide.c.c(applicationContext).c(applicationContext);
                    c6.getClass();
                    c6.o(new m(appCompatImageView));
                    return;
                }
                return;
            case 1:
                j jVar = (j) obj;
                jVar.f1705u = null;
                jVar.f1706v = -1L;
                jVar.f1707w = 0;
                return;
            case 2:
                com.bumptech.glide.d.y(((y) obj).f17764q);
                return;
            case 3:
                MainActivity mainActivity = (MainActivity) obj;
                mainActivity.f19660V = null;
                mainActivity.L();
                return;
            default:
                d0 d0Var = (d0) obj;
                if (d0Var.f24753b == dialogInterface) {
                    d0Var.f24753b = null;
                    return;
                }
                return;
        }
    }
}
