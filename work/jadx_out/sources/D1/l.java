package D1;

import B1.C0035p;
import B1.r;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class l extends FrameLayout implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final ImageButton f870k;

    /* renamed from: l, reason: collision with root package name */
    public final b f871l;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l(Context context, k kVar, b bVar) {
        super(context);
        Drawable drawable;
        this.f871l = bVar;
        setOnClickListener(this);
        ImageButton imageButton = new ImageButton(context);
        this.f870k = imageButton;
        String str = (String) r.f441d.f444c.a(AbstractC1293u7.f14512S0);
        if (!TextUtils.isEmpty(str) && !"default".equals(str)) {
            Resources b2 = A1.r.f67A.g.b();
            if (b2 != null) {
                try {
                } catch (Resources.NotFoundException unused) {
                    E1.k.d("Close button resource not found, falling back to default.");
                    drawable = null;
                }
                if ("white".equals(str)) {
                    drawable = b2.getDrawable(R.drawable.admob_close_button_white_circle_black_cross);
                } else {
                    if ("black".equals(str)) {
                        drawable = b2.getDrawable(R.drawable.admob_close_button_black_circle_white_cross);
                    }
                    drawable = null;
                }
                if (drawable == null) {
                    imageButton.setImageResource(android.R.drawable.btn_dialog);
                } else {
                    imageButton.setImageDrawable(drawable);
                    imageButton.setScaleType(ImageView.ScaleType.CENTER);
                }
            } else {
                imageButton.setImageResource(android.R.drawable.btn_dialog);
            }
        } else {
            imageButton.setImageResource(android.R.drawable.btn_dialog);
        }
        this.f870k.setBackgroundColor(0);
        this.f870k.setOnClickListener(this);
        ImageButton imageButton2 = this.f870k;
        E1.f fVar = C0035p.f435f.f436a;
        imageButton2.setPadding(E1.f.n(context, kVar.f866a), E1.f.k(context.getResources().getDisplayMetrics(), 0), E1.f.k(context.getResources().getDisplayMetrics(), kVar.f867b), E1.f.k(context.getResources().getDisplayMetrics(), kVar.f868c));
        this.f870k.setContentDescription("Interstitial close button");
        addView(this.f870k, new FrameLayout.LayoutParams(E1.f.k(context.getResources().getDisplayMetrics(), kVar.f869d + kVar.f866a + kVar.f867b), E1.f.k(context.getResources().getDisplayMetrics(), kVar.f869d + kVar.f868c), 17));
        C1161r7 c1161r7 = AbstractC1293u7.f14518T0;
        r rVar = r.f441d;
        long longValue = ((Long) rVar.f444c.a(c1161r7)).longValue();
        if (longValue <= 0) {
            return;
        }
        B0.l lVar = ((Boolean) rVar.f444c.a(AbstractC1293u7.U0)).booleanValue() ? new B0.l(1, this) : null;
        this.f870k.setAlpha(0.0f);
        this.f870k.animate().alpha(1.0f).setDuration(longValue).setListener(lVar);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b bVar = this.f871l;
        if (bVar != null) {
            bVar.f830G = 2;
            bVar.f832l.finish();
        }
    }
}
