package C3;

import D1.g;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.leftpage.widgets.F;
import java.util.ArrayList;
import java.util.List;
import r0.AbstractC2049D;
import r0.e0;
import w3.i0;
import w3.j0;

/* loaded from: classes.dex */
public final class d extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f747n;

    /* renamed from: o, reason: collision with root package name */
    public Context f748o;

    /* renamed from: p, reason: collision with root package name */
    public LayoutInflater f749p;

    /* renamed from: q, reason: collision with root package name */
    public List f750q;

    /* renamed from: r, reason: collision with root package name */
    public int f751r;

    /* renamed from: s, reason: collision with root package name */
    public Animation f752s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f753t;

    public /* synthetic */ d() {
        this.f747n = 1;
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        switch (this.f747n) {
            case 0:
                List list = this.f750q;
                if (list == null) {
                    return 0;
                }
                return list.size();
            default:
                List list2 = this.f750q;
                if (list2 == null) {
                    return 0;
                }
                return list2.size();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    @Override // r0.AbstractC2049D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(e0 e0Var, int i6) {
        int i7;
        int dimensionPixelSize;
        int i8;
        Bitmap bitmap;
        ImageView imageView;
        ViewGroup.LayoutParams layoutParams;
        int i9 = -16777216;
        switch (this.f747n) {
            case 0:
                c cVar = (c) e0Var;
                List list = this.f750q;
                if (list != null && i6 < list.size()) {
                    cVar.f743E.setBackgroundColor(((a) this.f750q.get(i6)).f738b);
                    String str = ((a) this.f750q.get(i6)).f739c;
                    TextView textView = cVar.f744F;
                    textView.setText(str);
                    String str2 = ((a) this.f750q.get(i6)).f740d;
                    TextView textView2 = cVar.f745G;
                    textView2.setText(str2);
                    if (this.f753t) {
                        i7 = -1;
                    } else {
                        i7 = -16777216;
                    }
                    textView.setTextColor(i7);
                    if (this.f753t) {
                        i9 = -1;
                    }
                    textView2.setTextColor(i9);
                    if (i6 > this.f751r) {
                        cVar.f23681k.startAnimation(this.f752s);
                        this.f751r = i6;
                        return;
                    }
                    return;
                }
                return;
            default:
                f fVar = (f) e0Var;
                List list2 = this.f750q;
                if (list2 != null && i6 < list2.size()) {
                    Context context = this.f748o;
                    if (context instanceof Launcher) {
                        Launcher launcher = (Launcher) context;
                        if (launcher.getDeviceProfile() != null) {
                            i8 = launcher.getDeviceProfile().f17776G;
                            dimensionPixelSize = (int) (i8 * 0.85f);
                            if (dimensionPixelSize > 0 && (imageView = fVar.f755E) != null && imageView.getLayoutParams() != null) {
                                ImageView imageView2 = fVar.f755E;
                                layoutParams = imageView2.getLayoutParams();
                                if (layoutParams.width == dimensionPixelSize || layoutParams.height != dimensionPixelSize) {
                                    layoutParams.width = dimensionPixelSize;
                                    layoutParams.height = dimensionPixelSize;
                                    imageView2.setLayoutParams(layoutParams);
                                }
                            }
                            fVar.f756F.setText(((F) this.f750q.get(i6)).f18627b);
                            if (this.f753t) {
                                i9 = -1;
                            }
                            fVar.f756F.setTextColor(i9);
                            bitmap = ((F) this.f750q.get(i6)).f18629d;
                            ImageView imageView3 = fVar.f755E;
                            if (bitmap != null) {
                                imageView3.setImageBitmap(((F) this.f750q.get(i6)).f18629d);
                            } else if (((F) this.f750q.get(i6)).f18627b != null) {
                                int i10 = i0.f24782f;
                                g gVar = new g(5);
                                String str3 = "";
                                gVar.f862c = "";
                                gVar.e = new RectShape();
                                gVar.f863d = Typeface.create("sans-serif-light", 0);
                                gVar.f861b = -1;
                                String[] split = ((F) this.f750q.get(i6)).f18627b.split(" ");
                                if (split.length > 1) {
                                    if (!TextUtils.isEmpty(split[0])) {
                                        str3 = "" + split[0].substring(0, 1);
                                    }
                                    if (!TextUtils.isEmpty(split[1])) {
                                        str3 = str3 + split[1].substring(0, 1);
                                    }
                                } else if (!TextUtils.isEmpty(split[0])) {
                                    str3 = "" + split[0].substring(0, 1);
                                }
                                gVar.e = new OvalShape();
                                gVar.f862c = str3;
                                imageView3.setImageDrawable(new i0(gVar));
                            } else {
                                imageView3.setImageResource(R.drawable.ic_contact);
                            }
                            if (i6 > this.f751r) {
                                fVar.f23681k.startAnimation(this.f752s);
                                this.f751r = i6;
                                return;
                            }
                            return;
                        }
                    }
                    Launcher l2 = j0.l(context);
                    if (l2 != null && l2.getDeviceProfile() != null) {
                        i8 = l2.getDeviceProfile().f17776G;
                        dimensionPixelSize = (int) (i8 * 0.85f);
                        if (dimensionPixelSize > 0) {
                        }
                        fVar.f756F.setText(((F) this.f750q.get(i6)).f18627b);
                        if (this.f753t) {
                        }
                        fVar.f756F.setTextColor(i9);
                        bitmap = ((F) this.f750q.get(i6)).f18629d;
                        ImageView imageView32 = fVar.f755E;
                        if (bitmap != null) {
                        }
                        if (i6 > this.f751r) {
                        }
                    } else {
                        dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.change_icon_size);
                        if (dimensionPixelSize > 0) {
                            ImageView imageView22 = fVar.f755E;
                            layoutParams = imageView22.getLayoutParams();
                            if (layoutParams.width == dimensionPixelSize) {
                            }
                            layoutParams.width = dimensionPixelSize;
                            layoutParams.height = dimensionPixelSize;
                            imageView22.setLayoutParams(layoutParams);
                        }
                        fVar.f756F.setText(((F) this.f750q.get(i6)).f18627b);
                        if (this.f753t) {
                        }
                        fVar.f756F.setTextColor(i9);
                        bitmap = ((F) this.f750q.get(i6)).f18629d;
                        ImageView imageView322 = fVar.f755E;
                        if (bitmap != null) {
                        }
                        if (i6 > this.f751r) {
                        }
                    }
                } else {
                    return;
                }
                break;
        }
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        switch (this.f747n) {
            case 0:
                return new c(this, this.f749p.inflate(R.layout.event_item, viewGroup, false));
            default:
                return new f(this, this.f749p.inflate(R.layout.recycler_starred_contact_item, viewGroup, false));
        }
    }

    public d(Context context, boolean z5) {
        this.f747n = 0;
        this.f750q = new ArrayList();
        this.f751r = -1;
        this.f748o = context;
        this.f749p = LayoutInflater.from(context);
        this.f752s = AnimationUtils.loadAnimation(context, android.R.anim.fade_in);
        this.f753t = z5;
    }
}
