package B3;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.P2;
import com.luutinhit.launcher6.RunnableC1648s1;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.Z2;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.j3;
import com.luutinhit.launcher6.k3;
import com.luutinhit.launcher6.l3;
import com.luutinhit.launcher6.widget.WidgetImageView;
import java.util.Objects;

/* loaded from: classes.dex */
public final class f extends LinearLayout implements View.OnLayoutChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public int f545k;

    /* renamed from: l, reason: collision with root package name */
    public int f546l;

    /* renamed from: m, reason: collision with root package name */
    public final int f547m;

    /* renamed from: n, reason: collision with root package name */
    public WidgetImageView f548n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f549o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f550p;

    /* renamed from: q, reason: collision with root package name */
    public final String f551q;

    /* renamed from: r, reason: collision with root package name */
    public Parcelable f552r;

    /* renamed from: s, reason: collision with root package name */
    public l3 f553s;

    /* renamed from: t, reason: collision with root package name */
    public P2 f554t;

    /* renamed from: u, reason: collision with root package name */
    public final Z2 f555u;

    /* renamed from: v, reason: collision with root package name */
    public final Launcher f556v;

    public f(Context context) {
        super(context, null, 0);
        LinearLayout.LayoutParams layoutParams;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, com.luutinhit.launcherios.g.f20301H, 0, 0);
        boolean z5 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(context).inflate(R.layout.widget_cell, (ViewGroup) this, true);
        this.f548n = (WidgetImageView) findViewById(R.id.widget_preview);
        this.f549o = (TextView) findViewById(R.id.widget_name);
        this.f550p = (TextView) findViewById(R.id.widget_dims);
        if (z5) {
            findViewById(R.id.widget_text).setVisibility(8);
        }
        Resources resources = context.getResources();
        Launcher launcher = (Launcher) context;
        this.f556v = launcher;
        this.f555u = new Z2(this);
        this.f551q = resources.getString(R.string.widget_dims_format);
        this.f547m = (int) (launcher.getDeviceProfile().f17780K * 2.6f);
        if (getId() == R.id.widget_full_preview_item) {
            int i6 = (int) (this.f547m * 0.8f);
            this.f546l = i6;
            this.f545k = i6 * 2;
        } else {
            int i7 = (int) (this.f547m * 0.8f);
            this.f546l = i7;
            this.f545k = i7;
        }
        setWillNotDraw(false);
        setClipToPadding(false);
        setAccessibilityDelegate(T1.b().f17369f);
        if (getId() == R.id.widget_full_preview_item) {
            layoutParams = new LinearLayout.LayoutParams(-1, -1);
        } else {
            int i8 = this.f547m;
            layoutParams = new LinearLayout.LayoutParams(i8, i8);
        }
        int i9 = z5 ? 0 : launcher.getDeviceProfile().f17774E;
        layoutParams.rightMargin = i9;
        layoutParams.leftMargin = i9;
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        setOrientation(1);
        setFocusable(true);
    }

    private String getTagToString() {
        if (!(getTag() instanceof c) && !(getTag() instanceof b)) {
            return "";
        }
        return getTag().toString();
    }

    public final void a() {
        Objects.toString(this.f549o.getText());
        this.f548n.animate().cancel();
        this.f548n.setBitmap(null);
        this.f549o.setText((CharSequence) null);
        this.f550p.setText((CharSequence) null);
        P2 p22 = this.f554t;
        if (p22 != null) {
            j3 j3Var = (j3) p22.f17276l;
            j3Var.cancel(true);
            Bitmap bitmap = j3Var.f18416h;
            if (bitmap != null) {
                j3Var.f18416h = null;
                ((l3) p22.f17277m).f18445j.post(new RunnableC1648s1(8, p22, bitmap));
            }
            this.f554t = null;
        }
    }

    public final void b() {
        k3 k3Var;
        if (this.f554t != null) {
            return;
        }
        int[] previewSize = getPreviewSize();
        String.format("[tag=%s] ensurePreview (%d, %d):", getTagToString(), Integer.valueOf(previewSize[0]), Integer.valueOf(previewSize[1]));
        l3 l3Var = this.f553s;
        Parcelable parcelable = this.f552r;
        int i6 = previewSize[0];
        int i7 = previewSize[1];
        l3Var.getClass();
        String str = i6 + "x" + i7;
        Objects.toString(parcelable);
        if (parcelable instanceof C1561c2) {
            C1561c2 c1561c2 = (C1561c2) parcelable;
            k3Var = new k3(((AppWidgetProviderInfo) c1561c2).provider, l3Var.f18442f.h(c1561c2), str);
        } else {
            ActivityInfo activityInfo = ((ResolveInfo) parcelable).activityInfo;
            k3Var = new k3(new ComponentName(activityInfo.packageName, activityInfo.name), com.luutinhit.launcher6.compat.q.b(), str);
        }
        j3 j3Var = new j3(l3Var, k3Var, parcelable, i6, i7, this);
        j3Var.executeOnExecutor(f3.f18262o, new Void[0]);
        this.f554t = new P2(l3Var, j3Var, 6, false);
    }

    public int getActualItemWidth() {
        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) getTag();
        return Math.min(getPreviewSize()[0], abstractC1584i1.f18363q * this.f556v.getDeviceProfile().f17780K);
    }

    public int[] getPreviewSize() {
        return new int[]{this.f545k, this.f546l};
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f548n = (WidgetImageView) findViewById(R.id.widget_preview);
        this.f549o = (TextView) findViewById(R.id.widget_name);
        this.f550p = (TextView) findViewById(R.id.widget_dims);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (getId() == R.id.widget_full_preview_item) {
            this.f545k = getWidth();
            this.f546l = getHeight();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        removeOnLayoutChangeListener(this);
        b();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (this.f555u.a(motionEvent)) {
            return true;
        }
        return onTouchEvent;
    }
}
