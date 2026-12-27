package com.luutinhit.launcher6.leftpage.widgets;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public abstract class BatteryWidget extends D3.d implements w3.X {

    /* renamed from: I1, reason: collision with root package name */
    public static final /* synthetic */ int f18522I1 = 0;

    /* renamed from: A1, reason: collision with root package name */
    public int f18523A1;

    /* renamed from: B1, reason: collision with root package name */
    public int f18524B1;

    /* renamed from: C1, reason: collision with root package name */
    public final int f18525C1;

    /* renamed from: D1, reason: collision with root package name */
    public final int f18526D1;

    /* renamed from: E1, reason: collision with root package name */
    public final int f18527E1;

    /* renamed from: F1, reason: collision with root package name */
    public final BroadcastReceiver f18528F1;

    /* renamed from: G1, reason: collision with root package name */
    public final ViewOnClickListenerC1611n f18529G1;

    /* renamed from: H1, reason: collision with root package name */
    public final int f18530H1;

    /* renamed from: b1, reason: collision with root package name */
    public final Handler f18531b1;

    /* renamed from: c1, reason: collision with root package name */
    public final int f18532c1;

    /* renamed from: d1, reason: collision with root package name */
    public boolean f18533d1;

    /* renamed from: e1, reason: collision with root package name */
    public boolean f18534e1;

    /* renamed from: f1, reason: collision with root package name */
    public boolean f18535f1;

    /* renamed from: g1, reason: collision with root package name */
    public final LinearLayoutRound f18536g1;
    public View.OnClickListener h1;

    /* renamed from: i1, reason: collision with root package name */
    public TextView f18537i1;
    public C1613p j1;

    /* renamed from: k1, reason: collision with root package name */
    public int f18538k1;

    /* renamed from: l1, reason: collision with root package name */
    public AtomicLong f18539l1;
    public TextViewCustomFont m1;

    /* renamed from: n1, reason: collision with root package name */
    public C1613p[] f18540n1;

    /* renamed from: o1, reason: collision with root package name */
    public TextViewCustomFont[] f18541o1;

    /* renamed from: p1, reason: collision with root package name */
    public TextViewCustomFont[] f18542p1;

    /* renamed from: q1, reason: collision with root package name */
    public ArrayList f18543q1;

    /* renamed from: r1, reason: collision with root package name */
    public Drawable f18544r1;

    /* renamed from: s1, reason: collision with root package name */
    public Drawable f18545s1;

    /* renamed from: t1, reason: collision with root package name */
    public Drawable f18546t1;

    /* renamed from: u1, reason: collision with root package name */
    public Drawable f18547u1;

    /* renamed from: v1, reason: collision with root package name */
    public Drawable f18548v1;
    public Drawable w1;

    /* renamed from: x1, reason: collision with root package name */
    public int f18549x1;

    /* renamed from: y1, reason: collision with root package name */
    public float f18550y1;

    /* renamed from: z1, reason: collision with root package name */
    public int f18551z1;

    public BatteryWidget(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6);
        int i8;
        this.f18531b1 = new Handler(Looper.getMainLooper());
        this.f18535f1 = false;
        this.f18538k1 = -1;
        this.f18528F1 = new BroadcastReceiver() { // from class: com.luutinhit.launcher6.leftpage.widgets.BatteryWidget.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                BatteryWidget batteryWidget = BatteryWidget.this;
                if (batteryWidget.f18530H1 == 2) {
                    if (intent == null || !"android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                        intent = null;
                    }
                    batteryWidget.Q0(intent);
                    return;
                }
                int K02 = BatteryWidget.K0(intent);
                if (K02 >= 0) {
                    batteryWidget.S0(K02);
                } else {
                    batteryWidget.O0();
                }
            }
        };
        ViewOnClickListenerC1611n viewOnClickListenerC1611n = new ViewOnClickListenerC1611n(this, 0);
        this.f18529G1 = viewOnClickListenerC1611n;
        this.f18530H1 = i7;
        this.f18533d1 = o0();
        this.f18532c1 = getDefaultWidgetPadding();
        if (i7 == 2) {
            i8 = R.layout.battery_widget_4x2;
        } else {
            i8 = R.layout.battery_widget_2x2;
        }
        try {
            LayoutInflater.from(context).inflate(i8, (ViewGroup) this, true);
            this.f18536g1 = (LinearLayoutRound) findViewById(R.id.battery_widget_content);
            this.f18525C1 = android.support.v4.media.session.i.l(context, R.color.widget_battery_ring_track_light);
            this.f18526D1 = android.support.v4.media.session.i.l(context, R.color.widget_battery_ring_track_dark);
            this.f18527E1 = android.support.v4.media.session.i.l(context, R.color.white_50);
            if (i7 == 2) {
                N0(context);
            } else {
                M0(context);
            }
            super.setOnClickListener(viewOnClickListenerC1611n);
            LinearLayoutRound linearLayoutRound = this.f18536g1;
            if (linearLayoutRound != null) {
                linearLayoutRound.setOnClickListener(viewOnClickListenerC1611n);
            }
            I0();
            if (i7 == 2 && q0()) {
                J0(r.c(context), true);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static int K0(Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra >= 0 && intExtra2 > 0) {
                return (intExtra * 100) / intExtra2;
            }
        }
        return -1;
    }

    public static Drawable P0(Context context, int i6) {
        Drawable drawable = context.getDrawable(i6);
        if (drawable != null) {
            return android.support.v4.media.session.i.R(drawable.mutate());
        }
        return null;
    }

    @Override // D3.d
    public final void C0() {
        if (!q0()) {
            m0(Launcher.isUseLiquidGlass);
            L();
            I0();
            if (B()) {
                G();
            }
        }
    }

    public final void I0() {
        boolean z5;
        int i6;
        int i7;
        LinearLayoutRound linearLayoutRound = this.f18536g1;
        if (linearLayoutRound != null) {
            int i8 = this.f18530H1;
            boolean z6 = true;
            float x02 = x0(i8, linearLayoutRound, true, this.f18532c1);
            boolean B5 = B();
            this.f18534e1 = B5;
            boolean o02 = o0();
            D3.d.l0(this.f18536g1, B5, o02, x02);
            if (!B5 && !o02) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (i8 == 2) {
                ArrayList arrayList = this.f18543q1;
                if (arrayList != null) {
                    if (!q0() && !r.e(getContext())) {
                        z6 = false;
                    }
                    J0(arrayList, z6);
                    return;
                }
                return;
            }
            TextView textView = this.f18537i1;
            if (textView != null) {
                if (z5) {
                    i7 = -1;
                } else {
                    i7 = -16777216;
                }
                textView.setTextColor(i7);
            }
            C1613p c1613p = this.j1;
            if (c1613p != null) {
                if (z5) {
                    i6 = this.f18527E1;
                } else {
                    i6 = this.f18525C1;
                }
                c1613p.a(1, Math.max(this.f18538k1, 0), -1, i6, false, true);
            }
        }
    }

    public final void J0(ArrayList arrayList, boolean z5) {
        boolean z6;
        int i6;
        int i7;
        int i8;
        C1614q c1614q;
        int i9;
        String string;
        int i10;
        if (this.f18540n1 != null && this.f18541o1 != null && this.f18542p1 != null) {
            this.f18543q1 = arrayList;
            TextViewCustomFont textViewCustomFont = this.m1;
            if (textViewCustomFont != null) {
                if (!q0() && !z5) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                textViewCustomFont.setVisibility(i10);
            }
            if (!B() && !o0()) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (z6) {
                i6 = -1;
            } else {
                i6 = -16777216;
            }
            Context context = getContext();
            if (z6) {
                i7 = R.color.widget_battery_label_dark;
            } else {
                i7 = R.color.widget_battery_label_light;
            }
            int l2 = android.support.v4.media.session.i.l(context, i7);
            if (z6) {
                i8 = this.f18526D1;
            } else {
                i8 = this.f18525C1;
            }
            int i11 = i8;
            for (int i12 = 0; i12 < 4; i12++) {
                if (i12 < arrayList.size()) {
                    c1614q = (C1614q) arrayList.get(i12);
                } else {
                    c1614q = null;
                }
                if (c1614q != null) {
                    C1613p c1613p = this.f18540n1[i12];
                    if (c1613p != null) {
                        c1613p.a(c1614q.f18944a, c1614q.f18946c, i6, i11, c1614q.f18947d, true);
                    }
                    TextViewCustomFont textViewCustomFont2 = this.f18541o1[i12];
                    if (textViewCustomFont2 != null) {
                        int i13 = c1614q.f18946c;
                        if (i13 >= 0) {
                            string = getContext().getString(R.string.widget_battery_percent_format, Integer.valueOf(i13));
                        } else {
                            string = getContext().getString(R.string.widget_battery_no_device);
                        }
                        textViewCustomFont2.setText(string);
                        this.f18541o1[i12].setTextColor(i6);
                    }
                    TextViewCustomFont textViewCustomFont3 = this.f18542p1[i12];
                    if (textViewCustomFont3 != null) {
                        textViewCustomFont3.setText(c1614q.f18945b);
                        this.f18542p1[i12].setTextColor(l2);
                    }
                } else {
                    C1613p c1613p2 = this.f18540n1[i12];
                    if (c1613p2 != null) {
                        i9 = R.string.widget_battery_no_device;
                        c1613p2.a(5, -1, l2, i11, false, false);
                    } else {
                        i9 = R.string.widget_battery_no_device;
                    }
                    TextViewCustomFont textViewCustomFont4 = this.f18541o1[i12];
                    if (textViewCustomFont4 != null) {
                        textViewCustomFont4.setText(i9);
                        this.f18541o1[i12].setTextColor(l2);
                    }
                    TextViewCustomFont textViewCustomFont5 = this.f18542p1[i12];
                    if (textViewCustomFont5 != null) {
                        textViewCustomFont5.setText(i9);
                        this.f18542p1[i12].setTextColor(l2);
                    }
                }
            }
        }
    }

    public final void L0() {
        if (q0()) {
            View.OnClickListener onClickListener = this.h1;
            if (onClickListener != null) {
                onClickListener.onClick(this);
                return;
            }
            return;
        }
        Launcher launcher = this.f897P0;
        if (launcher == null) {
            launcher = w3.j0.l(getContext());
        }
        if (launcher == null || !launcher.isShaking()) {
            if (this.f18530H1 == 2 && !r.e(getContext())) {
                R0();
                return;
            }
            try {
                Intent intent = new Intent("android.intent.action.POWER_USAGE_SUMMARY");
                intent.addFlags(268435456);
                getContext().startActivity(intent);
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public final void M0(Context context) {
        this.f18549x1 = context.getResources().getDimensionPixelSize(R.dimen.battery_widget_progress_size);
        this.f18550y1 = context.getResources().getDimensionPixelSize(R.dimen.battery_widget_progress_stroke) * 1.1f;
        this.f18551z1 = -16711936;
        this.f18523A1 = -16711936;
        this.f18524B1 = -65536;
        this.f18544r1 = context.getDrawable(R.drawable.ic_battery_90);
        ImageView imageView = (ImageView) findViewById(R.id.widget_battery_progress);
        this.f18537i1 = (TextView) findViewById(R.id.widget_battery_text);
        C1613p c1613p = new C1613p(this, false, 10, 10);
        this.j1 = c1613p;
        if (imageView != null) {
            imageView.setImageDrawable(c1613p);
        }
    }

    public final void N0(Context context) {
        this.f18539l1 = new AtomicLong(0L);
        this.f18549x1 = getResources().getDimensionPixelSize(R.dimen.widget_battery_4x2_ring_size);
        this.f18550y1 = getResources().getDimensionPixelSize(R.dimen.widget_battery_4x2_ring_stroke);
        this.f18551z1 = android.support.v4.media.session.i.l(context, R.color.widget_battery_green);
        this.f18523A1 = android.support.v4.media.session.i.l(context, R.color.widget_battery_amber);
        this.f18524B1 = android.support.v4.media.session.i.l(context, R.color.widget_battery_red);
        this.f18544r1 = P0(context, R.drawable.ic_battery_90);
        this.f18545s1 = P0(context, R.drawable.ic_widget_bt_headphones);
        this.f18546t1 = P0(context, R.drawable.ic_widget_bt_watch);
        this.f18547u1 = P0(context, R.drawable.ic_widget_bt_speaker);
        this.f18548v1 = P0(context, R.drawable.ic_widget_bt_device);
        this.w1 = P0(context, R.drawable.ic_widget_bolt);
        this.m1 = (TextViewCustomFont) findViewById(R.id.battery_bt_permission_hint);
        this.f18540n1 = new C1613p[4];
        this.f18541o1 = new TextViewCustomFont[4];
        this.f18542p1 = new TextViewCustomFont[4];
        int[] iArr = {R.id.battery_slot_0_ring, R.id.battery_slot_1_ring, R.id.battery_slot_2_ring, R.id.battery_slot_3_ring};
        int[] iArr2 = {R.id.battery_slot_0_percent, R.id.battery_slot_1_percent, R.id.battery_slot_2_percent, R.id.battery_slot_3_percent};
        int[] iArr3 = {R.id.battery_slot_0_name, R.id.battery_slot_1_name, R.id.battery_slot_2_name, R.id.battery_slot_3_name};
        for (int i6 = 0; i6 < 4; i6++) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(iArr[i6]);
            this.f18541o1[i6] = (TextViewCustomFont) findViewById(iArr2[i6]);
            this.f18542p1[i6] = (TextViewCustomFont) findViewById(iArr3[i6]);
            this.f18540n1[i6] = new C1613p(this, true, 15, 25);
            if (appCompatImageView != null) {
                appCompatImageView.setImageDrawable(this.f18540n1[i6]);
            }
        }
        TextViewCustomFont textViewCustomFont = this.m1;
        if (textViewCustomFont != null) {
            textViewCustomFont.setOnClickListener(new ViewOnClickListenerC1611n(this, 1));
        }
    }

    public final void O0() {
        f3.f18262o.execute(new B3.t(9, this, getContext().getApplicationContext()));
    }

    public final void Q0(final Intent intent) {
        final AtomicLong atomicLong = this.f18539l1;
        if (atomicLong == null) {
            return;
        }
        final Context applicationContext = getContext().getApplicationContext();
        final long incrementAndGet = atomicLong.incrementAndGet();
        final boolean e = r.e(applicationContext);
        f3.f18262o.execute(new Runnable() { // from class: com.luutinhit.launcher6.leftpage.widgets.m
            /* JADX WARN: Can't wrap try/catch for region: R(13:62|63|(4:91|92|93|(2:95|(10:99|66|67|(1:69)(1:88)|70|(1:72)(1:85)|73|(2:75|(2:80|81))(2:82|(1:84))|77|78)))|65|66|67|(0)(0)|70|(0)(0)|73|(0)(0)|77|78) */
            /* JADX WARN: Code restructure failed: missing block: B:114:0x0188, code lost:
            
                r0 = r9.size();
             */
            /* JADX WARN: Code restructure failed: missing block: B:115:0x018e, code lost:
            
                if (r12 >= r0) goto L155;
             */
            /* JADX WARN: Code restructure failed: missing block: B:116:0x0190, code lost:
            
                r2 = r9.get(r12);
                r12 = r12 + 1;
                r2 = (com.luutinhit.launcher6.leftpage.widgets.C1614q) r2;
             */
            /* JADX WARN: Code restructure failed: missing block: B:117:0x019c, code lost:
            
                if (r7.size() < 4) goto L113;
             */
            /* JADX WARN: Code restructure failed: missing block: B:118:0x019f, code lost:
            
                r7.add(r2);
             */
            /* JADX WARN: Code restructure failed: missing block: B:86:0x0160, code lost:
            
                if (android.text.TextUtils.isEmpty(r15) == false) goto L99;
             */
            /* JADX WARN: Removed duplicated region for block: B:69:0x014b A[Catch: all -> 0x0163, TryCatch #1 {all -> 0x0163, blocks: (B:67:0x0145, B:69:0x014b, B:70:0x0151, B:85:0x0158), top: B:66:0x0145 }] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0157  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x0170 A[Catch: all -> 0x01a3, TryCatch #2 {all -> 0x01a3, blocks: (B:40:0x00c7, B:42:0x00d1, B:44:0x00d9, B:47:0x00e1, B:49:0x00e7, B:52:0x00ef, B:53:0x00f9, B:55:0x00ff, B:58:0x0108, B:63:0x0124, B:73:0x0165, B:75:0x0170, B:82:0x017a, B:84:0x0180, B:114:0x0188, B:116:0x0190, B:118:0x019f), top: B:39:0x00c7 }] */
            /* JADX WARN: Removed duplicated region for block: B:82:0x017a A[Catch: all -> 0x01a3, TryCatch #2 {all -> 0x01a3, blocks: (B:40:0x00c7, B:42:0x00d1, B:44:0x00d9, B:47:0x00e1, B:49:0x00e7, B:52:0x00ef, B:53:0x00f9, B:55:0x00ff, B:58:0x0108, B:63:0x0124, B:73:0x0165, B:75:0x0170, B:82:0x017a, B:84:0x0180, B:114:0x0188, B:116:0x0190, B:118:0x019f), top: B:39:0x00c7 }] */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0158 A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #1 {all -> 0x0163, blocks: (B:67:0x0145, B:69:0x014b, B:70:0x0151, B:85:0x0158), top: B:66:0x0145 }] */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0150  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z5;
                int i6;
                BluetoothAdapter bluetoothAdapter;
                Set<BluetoothDevice> bondedDevices;
                BluetoothDevice next;
                boolean z6;
                Object invoke;
                int intValue;
                String str;
                final BatteryWidget batteryWidget = BatteryWidget.this;
                Context context = applicationContext;
                Intent intent2 = intent;
                final long j6 = incrementAndGet;
                final AtomicLong atomicLong2 = atomicLong;
                final boolean z7 = e;
                int i7 = BatteryWidget.f18522I1;
                batteryWidget.getClass();
                Intent intent3 = intent2;
                final ArrayList arrayList = new ArrayList(4);
                if (intent3 == null) {
                    try {
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                        if (f3.f18256i) {
                            intent3 = context.registerReceiver(null, intentFilter, 2);
                        } else {
                            intent3 = context.registerReceiver(null, intentFilter);
                        }
                    } catch (Throwable unused) {
                    }
                }
                int i8 = 0;
                int i9 = 100;
                if (intent3 != null) {
                    int intExtra = intent3.getIntExtra("level", -1);
                    int intExtra2 = intent3.getIntExtra("scale", -1);
                    if (intExtra >= 0 && intExtra2 > 0) {
                        i6 = Math.max(0, Math.min(100, (intExtra * 100) / intExtra2));
                    } else {
                        i6 = -1;
                    }
                    int intExtra3 = intent3.getIntExtra("status", -1);
                    if (intent3.getIntExtra("plugged", 0) == 0 && intExtra3 != 2) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                } else {
                    z5 = false;
                    i6 = -1;
                }
                if (i6 < 0) {
                    try {
                        BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
                        if (batteryManager != null) {
                            int intProperty = batteryManager.getIntProperty(4);
                            if (intProperty >= 0 && intProperty <= 100) {
                                i6 = intProperty;
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                arrayList.add(new C1614q(1, i6, context.getString(R.string.widget_battery_phone), z5));
                if (r.e(context)) {
                    if (!r.f18948a) {
                        synchronized (r.class) {
                            if (!r.f18948a) {
                                try {
                                    r.f18949b = BluetoothDevice.class.getMethod("isConnected", null);
                                } catch (Throwable unused3) {
                                }
                                try {
                                    r.f18950c = BluetoothDevice.class.getMethod("getBatteryLevel", null);
                                } catch (Throwable unused4) {
                                }
                                r.f18948a = true;
                            }
                        }
                    }
                    try {
                        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
                        if (bluetoothManager != null) {
                            bluetoothAdapter = bluetoothManager.getAdapter();
                        } else {
                            bluetoothAdapter = null;
                        }
                        if (bluetoothAdapter != null && bluetoothAdapter.isEnabled() && (bondedDevices = bluetoothAdapter.getBondedDevices()) != null && !bondedDevices.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList(3);
                            Iterator<BluetoothDevice> it = bondedDevices.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                next = it.next();
                                if (next != null) {
                                    Method method = r.f18949b;
                                    if (method == null) {
                                        z6 = false;
                                    } else {
                                        try {
                                            z6 = Boolean.TRUE.equals(method.invoke(next, null));
                                        } catch (Throwable unused5) {
                                            z6 = false;
                                        }
                                    }
                                    if (z6) {
                                        Method method2 = r.f18950c;
                                        if (method2 != null) {
                                            try {
                                                invoke = method2.invoke(next, null);
                                            } catch (Throwable unused6) {
                                            }
                                            if (invoke instanceof Integer) {
                                                Integer num = (Integer) invoke;
                                                if (num.intValue() >= 0 && num.intValue() <= i9) {
                                                    intValue = num.intValue();
                                                    if (Build.VERSION.SDK_INT < 30) {
                                                        str = next.getAlias();
                                                    } else {
                                                        str = null;
                                                    }
                                                    if (!TextUtils.isEmpty(str)) {
                                                        str = next.getName();
                                                    }
                                                    C1614q c1614q = new C1614q(r.d(next, str), intValue, str, false);
                                                    if (intValue >= 0) {
                                                        arrayList.add(c1614q);
                                                        if (arrayList.size() >= 4) {
                                                            break;
                                                        }
                                                    } else if (arrayList2.size() < 3) {
                                                        arrayList2.add(c1614q);
                                                    }
                                                    i9 = 100;
                                                }
                                            }
                                        }
                                        intValue = -1;
                                        if (Build.VERSION.SDK_INT < 30) {
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                        }
                                        C1614q c1614q2 = new C1614q(r.d(next, str), intValue, str, false);
                                        if (intValue >= 0) {
                                        }
                                        i9 = 100;
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused7) {
                    }
                }
                batteryWidget.f18531b1.post(new Runnable() { // from class: com.luutinhit.launcher6.leftpage.widgets.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i10 = BatteryWidget.f18522I1;
                        BatteryWidget batteryWidget2 = BatteryWidget.this;
                        batteryWidget2.getClass();
                        if (j6 == atomicLong2.get() && batteryWidget2.isAttachedToWindow()) {
                            batteryWidget2.J0(arrayList, z7);
                        }
                    }
                });
                return;
                str = "Bluetooth";
                C1614q c1614q22 = new C1614q(r.d(next, str), intValue, str, false);
                if (intValue >= 0) {
                }
                i9 = 100;
            }
        });
    }

    public final void R0() {
        Activity activity;
        boolean t5;
        if (Build.VERSION.SDK_INT >= 31) {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = contextWrapper.getBaseContext();
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.BLUETOOTH_CONNECT")) {
                    if (i6 >= 32) {
                        t5 = D.c.v(activity);
                    } else if (i6 == 31) {
                        t5 = D.c.u(activity);
                    } else if (i6 >= 23) {
                        t5 = D.c.t(activity);
                    }
                    if (!t5 || !getContext().getApplicationContext().getSharedPreferences("battery_widget_prefs", 0).getBoolean("requested_bt_connect", false)) {
                        getContext().getApplicationContext().getSharedPreferences("battery_widget_prefs", 0).edit().putBoolean("requested_bt_connect", true).apply();
                        android.support.v4.media.session.i.E(activity, new String[]{"android.permission.BLUETOOTH_CONNECT"}, 1092);
                        return;
                    }
                }
                t5 = false;
                if (!t5) {
                }
                getContext().getApplicationContext().getSharedPreferences("battery_widget_prefs", 0).edit().putBoolean("requested_bt_connect", true).apply();
                android.support.v4.media.session.i.E(activity, new String[]{"android.permission.BLUETOOTH_CONNECT"}, 1092);
                return;
            }
            try {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", getContext().getPackageName(), null));
                intent.addFlags(268435456);
                getContext().startActivity(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public final void S0(int i6) {
        boolean z5;
        int i7;
        int i8;
        if (i6 >= 0) {
            if (i6 != this.f18538k1 || this.j1 == null) {
                this.f18538k1 = i6;
                if (!B() && !o0()) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                C1613p c1613p = this.j1;
                if (c1613p != null) {
                    if (z5) {
                        i8 = this.f18527E1;
                    } else {
                        i8 = this.f18525C1;
                    }
                    i7 = i6;
                    c1613p.a(1, i7, -1, i8, false, true);
                } else {
                    i7 = i6;
                }
                TextView textView = this.f18537i1;
                if (textView != null) {
                    textView.setText(getContext().getString(R.string.widget_battery_percent_format, Integer.valueOf(i7)));
                }
            }
        }
    }

    @Override // w3.X
    public final void b(boolean z5) {
        this.f18533d1 = z5;
        I0();
    }

    @Override // D3.d
    public View getGlassCardView() {
        return this.f18536g1;
    }

    @Override // D3.y
    public final void i0() {
        this.f18531b1.removeCallbacksAndMessages(null);
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        boolean o02 = o0();
        m0(Launcher.isUseLiquidGlass);
        boolean B5 = B();
        if (this.f18533d1 != o02 || this.f18534e1 != B5) {
            this.f18533d1 = o02;
            I0();
        }
        if (B5) {
            b0();
        }
        if (z5 && !q0() && this.f18530H1 == 2) {
            Q0(null);
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Intent registerReceiver;
        super.onAttachedToWindow();
        m0(Launcher.isUseLiquidGlass);
        F0();
        I0();
        if (q0()) {
            if (this.f18530H1 == 2) {
                J0(r.c(getContext()), true);
                return;
            } else {
                O0();
                return;
            }
        }
        w0(this);
        int i6 = this.f18530H1;
        if (!this.f18535f1) {
            try {
                Context applicationContext = getContext().getApplicationContext();
                IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                if (i6 == 2) {
                    intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                    intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
                    intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
                    intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
                    intentFilter.addAction("android.bluetooth.device.action.BATTERY_LEVEL_CHANGED");
                }
                boolean z5 = f3.f18256i;
                BroadcastReceiver broadcastReceiver = this.f18528F1;
                if (z5) {
                    registerReceiver = applicationContext.registerReceiver(broadcastReceiver, intentFilter, 2);
                } else {
                    registerReceiver = applicationContext.registerReceiver(broadcastReceiver, intentFilter);
                }
                this.f18535f1 = true;
                if (i6 == 2) {
                    Q0(registerReceiver);
                    return;
                }
                int K02 = K0(registerReceiver);
                if (K02 >= 0) {
                    S0(K02);
                } else {
                    O0();
                }
            } catch (Throwable th) {
                th.getMessage();
                if (i6 == 2) {
                    Q0(null);
                } else {
                    O0();
                }
            }
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AtomicLong atomicLong = this.f18539l1;
        if (atomicLong != null) {
            atomicLong.incrementAndGet();
        }
        this.f18531b1.removeCallbacksAndMessages(null);
        if (this.f18535f1) {
            try {
                getContext().getApplicationContext().unregisterReceiver(this.f18528F1);
            } catch (Throwable unused) {
            }
            this.f18535f1 = false;
        }
        D0(this);
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (B0(Launcher.isUseLiquidGlass, this.f18534e1)) {
            I0();
            G();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        s0(this.f18530H1, i6, i7);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        TextViewCustomFont textViewCustomFont;
        super.onWindowVisibilityChanged(i6);
        if (this.f18530H1 == 2 && i6 == 0 && isAttachedToWindow() && !q0() && (textViewCustomFont = this.m1) != null && textViewCustomFont.getVisibility() == 0 && r.e(getContext())) {
            Q0(null);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.h1 = onClickListener;
        super.setOnClickListener(this.f18529G1);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a;
        super.setOnLongClickListener(onLongClickListener);
        LinearLayoutRound linearLayoutRound = this.f18536g1;
        if (linearLayoutRound != null) {
            if (onLongClickListener != null) {
                viewOnLongClickListenerC1598a = new ViewOnLongClickListenerC1598a(this, onLongClickListener, 2);
            } else {
                viewOnLongClickListenerC1598a = null;
            }
            linearLayoutRound.setOnLongClickListener(viewOnLongClickListenerC1598a);
        }
    }
}
