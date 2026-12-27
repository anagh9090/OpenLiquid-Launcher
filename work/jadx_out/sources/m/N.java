package m;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class N extends G.b {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f22412h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f22413i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ WeakReference f22414j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O f22415k;

    public N(O o5, int i6, int i7, WeakReference weakReference) {
        this.f22415k = o5;
        this.f22412h = i6;
        this.f22413i = i7;
        this.f22414j = weakReference;
    }

    @Override // G.b
    public final void j(Typeface typeface) {
        int i6;
        boolean z5;
        if (Build.VERSION.SDK_INT >= 28 && (i6 = this.f22412h) != -1) {
            if ((this.f22413i & 2) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            typeface = Typeface.create(typeface, i6, z5);
        }
        O o5 = this.f22415k;
        if (o5.f22439m) {
            o5.f22438l = typeface;
            TextView textView = (TextView) this.f22414j.get();
            if (textView != null) {
                WeakHashMap weakHashMap = O.S.f2213a;
                if (textView.isAttachedToWindow()) {
                    textView.post(new D.b(textView, typeface, o5.f22436j, 5));
                } else {
                    textView.setTypeface(typeface, o5.f22436j);
                }
            }
        }
    }

    @Override // G.b
    public final void i(int i6) {
    }
}
