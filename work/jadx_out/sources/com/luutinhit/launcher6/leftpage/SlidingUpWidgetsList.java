package com.luutinhit.launcher6.leftpage;

import A3.f;
import C3.b;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bumptech.glide.c;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import java.util.ArrayList;
import o3.g;
import p3.C2015j;
import p3.InterfaceC2014i;
import r3.C2094b;
import r3.C2095c;

/* loaded from: classes.dex */
public class SlidingUpWidgetsList extends f implements InterfaceC2014i {

    /* renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f18453g0 = 0;

    /* renamed from: V, reason: collision with root package name */
    public final Launcher f18454V;

    /* renamed from: W, reason: collision with root package name */
    public C2015j f18455W;

    /* renamed from: a0, reason: collision with root package name */
    public RecyclerView f18456a0;

    /* renamed from: b0, reason: collision with root package name */
    public final ArrayList f18457b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f18458c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f18459d0;

    /* renamed from: e0, reason: collision with root package name */
    public LinearLayoutRound f18460e0;
    public o3.f f0;

    public SlidingUpWidgetsList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18457b0 = new ArrayList();
        Launcher launcher = (Launcher) context;
        this.f18454V = launcher;
        this.f18458c0 = launcher.getDeviceProfile().f17774E;
        this.f18459d0 = launcher.isDarkMode;
    }

    @Override // A3.f, android.view.View
    public final void onFinishInflate() {
        int i6;
        super.onFinishInflate();
        this.f18456a0 = (RecyclerView) findViewById(R.id.left_page_widgets_lists);
        LinearLayoutRound linearLayoutRound = (LinearLayoutRound) findViewById(R.id.widgets_content_list);
        this.f18460e0 = linearLayoutRound;
        if (this.f18459d0) {
            i6 = -14935012;
        } else {
            i6 = -2565928;
        }
        linearLayoutRound.setDarkModeBackgroundColor(i6);
        findViewById(R.id.out_side_widgets_list).setOnClickListener(new b(15, this));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f18456a0.getLayoutParams();
        int i7 = this.f18458c0;
        double d6 = i7;
        double d7 = 0.68d * d6;
        int i8 = (int) d7;
        layoutParams.rightMargin = i8;
        layoutParams.leftMargin = i8;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) findViewById(R.id.search_box).getLayoutParams();
        int i9 = (int) (d7 + d6);
        layoutParams2.rightMargin = i9;
        layoutParams2.leftMargin = i9;
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager();
        this.f18456a0.l(new g(i7));
        this.f18456a0.setLayoutManager(staggeredGridLayoutManager);
        this.f18456a0.setItemAnimator(null);
        ArrayList arrayList = this.f18457b0;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList(2);
        arrayList2.add(new C2095c(R.drawable.sample_weather_widget_square, 10));
        arrayList2.add(new C2095c(R.drawable.sample_weather_widget, 11));
        Launcher launcher = this.f18454V;
        arrayList.add(new C2094b(R.drawable.sample_weather_widget, launcher.getString(R.string.weather), 1, arrayList2));
        ArrayList arrayList3 = new ArrayList(2);
        arrayList3.add(new C2095c(R.drawable.sample_music_2x2, 80));
        arrayList3.add(new C2095c(R.drawable.sample_music_4x2, 81));
        arrayList.add(new C2094b(R.drawable.sample_music_4x2, launcher.getString(R.string.widget_music), 1, arrayList3));
        ArrayList arrayList4 = new ArrayList(2);
        arrayList4.add(new C2095c(R.drawable.sample_battery_widget, 60));
        arrayList4.add(new C2095c(R.drawable.sample_battery_4x2, 61));
        arrayList.add(new C2094b(R.drawable.sample_battery_widget, launcher.getString(R.string.battery), 0, arrayList4));
        ArrayList arrayList5 = new ArrayList(2);
        arrayList5.add(new C2095c(R.drawable.sample_photo_widget, 30));
        arrayList5.add(new C2095c(R.drawable.sample_photo_4x2, 31));
        arrayList.add(new C2094b(R.drawable.sample_photo_widget, launcher.getString(R.string.picture), 0, arrayList5));
        ArrayList arrayList6 = new ArrayList(2);
        arrayList6.add(new C2095c(R.drawable.sample_notes_2x2, 90));
        arrayList6.add(new C2095c(R.drawable.sample_notes_4x2, 91));
        arrayList.add(new C2094b(R.drawable.sample_notes_4x2, launcher.getString(R.string.widget_notes), 1, arrayList6));
        ArrayList arrayList7 = new ArrayList(2);
        arrayList7.add(new C2095c(R.drawable.sample_countdown_2x2, 110));
        arrayList7.add(new C2095c(R.drawable.sample_countdown_4x2, 111));
        arrayList.add(new C2094b(R.drawable.sample_countdown_2x2, launcher.getString(R.string.widget_countdown), 0, arrayList7));
        ArrayList arrayList8 = new ArrayList(2);
        arrayList8.add(new C2095c(R.drawable.sample_calendar_widget, 40));
        arrayList8.add(new C2095c(R.drawable.sample_calendar_4x2, 41));
        arrayList.add(new C2094b(R.drawable.sample_calendar_widget, launcher.getString(R.string.calendar), 0, arrayList8));
        ArrayList arrayList9 = new ArrayList(1);
        arrayList9.add(new C2095c(R.drawable.sample_world_clock_4x2, 121));
        arrayList.add(new C2094b(R.drawable.sample_world_clock_4x2, launcher.getString(R.string.widget_world_clock), 1, arrayList9));
        ArrayList arrayList10 = new ArrayList(2);
        arrayList10.add(new C2095c(R.drawable.sample_app_suggestions_2x2, 70));
        arrayList10.add(new C2095c(R.drawable.sample_app_suggestions, 71));
        arrayList.add(new C2094b(R.drawable.sample_app_suggestions, launcher.getString(R.string.suggestions), 1, arrayList10));
        ArrayList arrayList11 = new ArrayList(1);
        arrayList11.add(new C2095c(R.drawable.sample_contact_favorite, 51));
        arrayList.add(new C2094b(R.drawable.sample_contact_favorite, launcher.getString(R.string.favorites), 1, arrayList11));
        ArrayList arrayList12 = new ArrayList(2);
        arrayList12.add(new C2095c(R.drawable.sample_digital_clock_widget, 22));
        arrayList12.add(new C2095c(R.drawable.sample_clock_widget, 24));
        arrayList.add(new C2094b(R.drawable.sample_digital_clock_widget, launcher.getString(R.string.clock), 0, arrayList12));
        C2015j c2015j = new C2015j(arrayList, this.f18459d0);
        this.f18455W = c2015j;
        c2015j.f23462s = this;
        this.f18456a0.setAdapter(c2015j);
    }

    public void setDarkMode(boolean z5) {
        int i6;
        this.f18459d0 = z5;
        LinearLayoutRound linearLayoutRound = this.f18460e0;
        if (linearLayoutRound != null) {
            if (z5) {
                i6 = -14935012;
            } else {
                i6 = -2565928;
            }
            linearLayoutRound.setDarkModeBackgroundColor(i6);
        }
        C2015j c2015j = this.f18455W;
        if (c2015j != null) {
            c2015j.f23458o = z5;
        }
    }

    public void setOnItemClickListener(o3.f fVar) {
        this.f0 = fVar;
    }

    public final void v() {
        RecyclerView recyclerView = this.f18456a0;
        if (recyclerView != null) {
            if (recyclerView.getAdapter() != null) {
                this.f18456a0.setAdapter(null);
            }
            this.f18456a0.getRecycledViewPool().a();
        }
        try {
            c.b(getContext().getApplicationContext()).e(20);
        } catch (Throwable unused) {
        }
    }
}
