package m;

import android.content.Context;
import android.view.View;
import android.view.Window;
import l.C1874a;

/* loaded from: classes.dex */
public final class M0 implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final C1874a f22410k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N0 f22411l;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, l.a] */
    public M0(N0 n02) {
        this.f22411l = n02;
        Context context = n02.f22416a.getContext();
        CharSequence charSequence = n02.f22421h;
        ?? obj = new Object();
        obj.f22124o = 4096;
        obj.f22126q = 4096;
        obj.f22131v = null;
        obj.f22132w = null;
        obj.f22133x = false;
        obj.f22134y = false;
        obj.f22135z = 16;
        obj.f22128s = context;
        obj.f22120k = charSequence;
        this.f22410k = obj;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        N0 n02 = this.f22411l;
        Window.Callback callback = n02.f22424k;
        if (callback != null && n02.f22425l) {
            callback.onMenuItemSelected(0, this.f22410k);
        }
    }
}
