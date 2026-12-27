package E3;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.activity.AppsLibraryCategoryActivity;
import com.luutinhit.launcherios.activity.ViewOnClickListenerC1681d;
import java.util.ArrayList;
import r0.e0;

/* loaded from: classes.dex */
public final class a extends e0 implements View.OnClickListener {

    /* renamed from: E, reason: collision with root package name */
    public final TextViewCustomFont f1086E;

    /* renamed from: F, reason: collision with root package name */
    public final AppCompatImageView f1087F;

    /* renamed from: G, reason: collision with root package name */
    public final TextViewCustomFont f1088G;

    /* renamed from: H, reason: collision with root package name */
    public final View f1089H;

    /* renamed from: I, reason: collision with root package name */
    public Boolean f1090I;

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ b f1091J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, View view) {
        super(view);
        this.f1091J = bVar;
        this.f1086E = (TextViewCustomFont) view.findViewById(R.id.label);
        this.f1087F = (AppCompatImageView) view.findViewById(R.id.icon_app);
        this.f1088G = (TextViewCustomFont) view.findViewById(R.id.apps_category);
        this.f1089H = view.findViewById(R.id.view);
        view.setOnClickListener(this);
    }

    public static void F(a aVar, boolean z5) {
        Boolean bool = aVar.f1090I;
        if (bool != null && bool.booleanValue() == z5) {
            return;
        }
        b bVar = aVar.f1091J;
        aVar.f23681k.setBackgroundResource(bVar.f1097s);
        aVar.f1086E.setTextColor(bVar.f1098t);
        aVar.f1088G.setTextColor(bVar.f1099u);
        View view = aVar.f1089H;
        if (view != null) {
            view.setBackgroundColor(bVar.f1100v);
        }
        aVar.f1090I = Boolean.valueOf(z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        final int h6;
        ?? r42;
        int i6;
        float f6;
        String str;
        b bVar = this.f1091J;
        if (bVar.f1092n != null && bVar.f1093o != null && (h6 = h()) != -1 && h6 < bVar.f1093o.size()) {
            J3.a aVar = (J3.a) bVar.f1093o.get(h6);
            final AppsLibraryCategoryActivity appsLibraryCategoryActivity = bVar.f1092n;
            int i7 = aVar.e;
            if (!appsLibraryCategoryActivity.isFinishing() && !appsLibraryCategoryActivity.isDestroyed()) {
                View inflate = appsLibraryCategoryActivity.getLayoutInflater().inflate(R.layout.dialog_choice_category, (ViewGroup) null);
                LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
                TextView textView = (TextView) inflate.findViewById(R.id.dialog_title);
                LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.list_categories_container);
                SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
                boolean F4 = com.bumptech.glide.d.F(appsLibraryCategoryActivity);
                com.bumptech.glide.d.a0(linearLayoutRound, F4);
                com.bumptech.glide.d.f0(textView, F4);
                com.bumptech.glide.d.X(smoothButton, F4);
                int[] iArr = {1, 2, 3, 4, 5, 6, 7, 8, 10, 11, 12, 9};
                String[] strArr = {appsLibraryCategoryActivity.getString(R.string.game), appsLibraryCategoryActivity.getString(R.string.audio), appsLibraryCategoryActivity.getString(R.string.video), appsLibraryCategoryActivity.getString(R.string.image), appsLibraryCategoryActivity.getString(R.string.social), appsLibraryCategoryActivity.getString(R.string.news), appsLibraryCategoryActivity.getString(R.string.maps), appsLibraryCategoryActivity.getString(R.string.productivity), appsLibraryCategoryActivity.getString(R.string.shopping_finance), appsLibraryCategoryActivity.getString(R.string.health_fitness), appsLibraryCategoryActivity.getString(R.string.education), appsLibraryCategoryActivity.getString(R.string.other)};
                E1.h hVar = new E1.h(appsLibraryCategoryActivity);
                androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
                dVar.f4885k = inflate;
                dVar.f4881f = true;
                androidx.appcompat.app.h f7 = hVar.f();
                com.bumptech.glide.d.M(f7);
                Resources resources = appsLibraryCategoryActivity.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_height);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_spacing);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_radius);
                int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_padding_horizontal);
                float dimension = resources.getDimension(R.dimen.smooth_dialog_choice_text_size);
                int i8 = 0;
                while (i8 < 12) {
                    int[] iArr2 = iArr;
                    final int i9 = iArr2[i8];
                    if (i9 == i7) {
                        r42 = 1;
                    } else {
                        r42 = 0;
                    }
                    int i10 = i7;
                    final androidx.appcompat.app.h hVar2 = f7;
                    SmoothButton smoothButton2 = new SmoothButton(appsLibraryCategoryActivity, null);
                    smoothButton2.setRoundRadius(dimensionPixelSize3);
                    smoothButton2.setTextSize(0, dimension);
                    smoothButton2.setPadding(dimensionPixelSize4, 0, dimensionPixelSize4, 0);
                    smoothButton2.setGravity(8388627);
                    smoothButton2.setTypeface(smoothButton2.getTypeface(), r42);
                    if (r42 != 0) {
                        i6 = dimensionPixelSize3;
                        f6 = dimension;
                        str = appsLibraryCategoryActivity.getString(R.string.smooth_dialog_choice_selected_format, strArr[i8]);
                    } else {
                        i6 = dimensionPixelSize3;
                        f6 = dimension;
                        str = strArr[i8];
                    }
                    smoothButton2.setText(str);
                    com.bumptech.glide.d.Z(smoothButton2, r42, F4);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dimensionPixelSize);
                    if (i8 < 11) {
                        layoutParams.bottomMargin = dimensionPixelSize2;
                    }
                    int i11 = dimensionPixelSize;
                    final String str2 = aVar.f1796d;
                    smoothButton2.setOnClickListener(new View.OnClickListener() { // from class: com.luutinhit.launcherios.activity.c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            int i12;
                            String str3 = str2;
                            AppsLibraryCategoryActivity appsLibraryCategoryActivity2 = AppsLibraryCategoryActivity.this;
                            E3.b bVar2 = appsLibraryCategoryActivity2.f19687O;
                            ArrayList arrayList = bVar2.f1093o;
                            int i13 = i9;
                            if (arrayList != null && (i12 = h6) >= 0 && i12 < arrayList.size()) {
                                ((J3.a) bVar2.f1093o.get(i12)).e = i13;
                                bVar2.g(i12);
                            }
                            try {
                                Intent intent = new Intent("com.luutinhit.launcherios.ACTION_UPDATE_CATEGORY");
                                intent.putExtra("EXTRA_COMPONENT_NAME", str3);
                                intent.putExtra("EXTRA_APP_CATEGORY", i13);
                                intent.setPackage(appsLibraryCategoryActivity2.getPackageName());
                                appsLibraryCategoryActivity2.sendBroadcast(intent);
                            } catch (Throwable th) {
                                th.getMessage();
                            }
                            appsLibraryCategoryActivity2.F();
                            hVar2.dismiss();
                        }
                    });
                    linearLayout.addView(smoothButton2, layoutParams);
                    i8++;
                    smoothButton = smoothButton;
                    f7 = hVar2;
                    dimensionPixelSize = i11;
                    iArr = iArr2;
                    i7 = i10;
                    dimensionPixelSize3 = i6;
                    dimension = f6;
                }
                SmoothButton smoothButton3 = smoothButton;
                androidx.appcompat.app.h hVar3 = f7;
                smoothButton3.setOnClickListener(new ViewOnClickListenerC1681d(hVar3, 0));
                hVar3.show();
                com.bumptech.glide.d.b(hVar3, appsLibraryCategoryActivity, false);
            }
        }
    }
}
