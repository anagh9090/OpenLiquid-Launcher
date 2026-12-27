package m;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final class N0 implements Y {

    /* renamed from: a, reason: collision with root package name */
    public Toolbar f22416a;

    /* renamed from: b, reason: collision with root package name */
    public int f22417b;

    /* renamed from: c, reason: collision with root package name */
    public View f22418c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f22419d;
    public Drawable e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f22420f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f22421h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f22422i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f22423j;

    /* renamed from: k, reason: collision with root package name */
    public Window.Callback f22424k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f22425l;

    /* renamed from: m, reason: collision with root package name */
    public C1922k f22426m;

    /* renamed from: n, reason: collision with root package name */
    public int f22427n;

    /* renamed from: o, reason: collision with root package name */
    public Drawable f22428o;

    public final void a(int i6) {
        View view;
        int i7 = this.f22417b ^ i6;
        this.f22417b = i6;
        if (i7 != 0) {
            if ((i7 & 4) != 0) {
                if ((i6 & 4) != 0) {
                    b();
                }
                int i8 = this.f22417b & 4;
                Toolbar toolbar = this.f22416a;
                if (i8 != 0) {
                    Drawable drawable = this.f22420f;
                    if (drawable == null) {
                        drawable = this.f22428o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i7 & 3) != 0) {
                c();
            }
            int i9 = i7 & 8;
            Toolbar toolbar2 = this.f22416a;
            if (i9 != 0) {
                if ((i6 & 8) != 0) {
                    toolbar2.setTitle(this.f22421h);
                    toolbar2.setSubtitle(this.f22422i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i7 & 16) != 0 && (view = this.f22418c) != null) {
                if ((i6 & 16) != 0) {
                    toolbar2.addView(view);
                } else {
                    toolbar2.removeView(view);
                }
            }
        }
    }

    public final void b() {
        if ((this.f22417b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.f22423j);
            Toolbar toolbar = this.f22416a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.f22427n);
            } else {
                toolbar.setNavigationContentDescription(this.f22423j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i6 = this.f22417b;
        if ((i6 & 2) != 0) {
            if ((i6 & 1) != 0) {
                drawable = this.e;
                if (drawable == null) {
                    drawable = this.f22419d;
                }
            } else {
                drawable = this.f22419d;
            }
        } else {
            drawable = null;
        }
        this.f22416a.setLogo(drawable);
    }
}
