package E1;

import A1.r;
import P.q;
import Z0.z;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Base64OutputStream;
import android.util.JsonWriter;
import android.util.SparseArray;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.app.C0176c;
import androidx.constraintlayout.widget.t;
import androidx.constraintlayout.widget.v;
import androidx.constraintlayout.widget.w;
import com.google.android.gms.internal.ads.B;
import com.google.android.gms.internal.ads.B2;
import com.google.android.gms.internal.ads.C0459b4;
import com.google.android.gms.internal.ads.C0633f4;
import com.google.android.gms.internal.ads.C0660fo;
import com.google.android.gms.internal.ads.C1199s1;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.L;
import com.google.android.gms.internal.ads.Lq;
import com.google.android.gms.internal.ads.Q5;
import com.google.android.gms.internal.ads.Qs;
import com.google.android.gms.internal.ads.Qv;
import com.google.android.gms.internal.ads.R5;
import com.google.android.gms.internal.ads.Up;
import com.google.android.gms.internal.ads.ZE;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import h3.C1793h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import l.DialogInterfaceOnKeyListenerC1885l;
import org.xmlpull.v1.XmlPullParserException;
import r2.InterfaceC2092a;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements i, Qv, InterfaceC2092a, ZE, h3.j, l1.a, q {

    /* renamed from: k, reason: collision with root package name */
    public int f1070k;

    /* renamed from: l, reason: collision with root package name */
    public Object f1071l;

    public /* synthetic */ h(int i6, Object obj) {
        this.f1071l = obj;
        this.f1070k = i6;
    }

    @Override // com.google.android.gms.internal.ads.ZE
    public boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ZE
    public int b() {
        if (((MediaCodecInfo[]) this.f1071l) == null) {
            this.f1071l = new MediaCodecList(this.f1070k).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f1071l).length;
    }

    @Override // com.google.android.gms.internal.ads.ZE
    public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // com.google.android.gms.internal.ads.ZE
    public boolean d(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // l1.a
    public z e(z zVar, X0.i iVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) zVar.get()).compress((Bitmap.CompressFormat) this.f1071l, this.f1070k, byteArrayOutputStream);
        zVar.e();
        return new g1.z(byteArrayOutputStream.toByteArray());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public androidx.appcompat.app.h f() {
        int i6;
        androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) this.f1071l;
        androidx.appcompat.app.h hVar = new androidx.appcompat.app.h(dVar.f4877a, this.f1070k);
        View view = dVar.e;
        androidx.appcompat.app.g gVar = hVar.f4915m;
        if (view != null) {
            gVar.f4903p = view;
        } else {
            CharSequence charSequence = dVar.f4880d;
            if (charSequence != null) {
                gVar.f4893d = charSequence;
                TextView textView = gVar.f4901n;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = dVar.f4879c;
            if (drawable != null) {
                gVar.f4899l = drawable;
                ImageView imageView = gVar.f4900m;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    gVar.f4900m.setImageDrawable(drawable);
                }
            }
        }
        if (dVar.f4883i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) dVar.f4878b.inflate(gVar.f4907t, (ViewGroup) null);
            if (dVar.f4886l) {
                i6 = gVar.f4908u;
            } else {
                i6 = gVar.f4909v;
            }
            Object obj = dVar.f4883i;
            ?? r8 = obj;
            if (obj == null) {
                r8 = new ArrayAdapter(dVar.f4877a, i6, R.id.text1, (Object[]) null);
            }
            gVar.f4904q = r8;
            gVar.f4905r = dVar.f4887m;
            if (dVar.f4884j != null) {
                alertController$RecycleListView.setOnItemClickListener(new C0176c(dVar, gVar));
            }
            if (dVar.f4886l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            gVar.e = alertController$RecycleListView;
        }
        View view2 = dVar.f4885k;
        if (view2 != null) {
            gVar.f4894f = view2;
            gVar.g = false;
        }
        hVar.setCancelable(dVar.f4881f);
        if (dVar.f4881f) {
            hVar.setCanceledOnTouchOutside(true);
        }
        hVar.setOnCancelListener(null);
        hVar.setOnDismissListener(dVar.g);
        DialogInterfaceOnKeyListenerC1885l dialogInterfaceOnKeyListenerC1885l = dVar.f4882h;
        if (dialogInterfaceOnKeyListenerC1885l != null) {
            hVar.setOnKeyListener(dialogInterfaceOnKeyListenerC1885l);
        }
        return hVar;
    }

    @Override // P.q
    public boolean g(View view) {
        ((BottomSheetBehavior) this.f1071l).A(this.f1070k);
        return true;
    }

    public int h() {
        if ((this.f1070k & 128) != 0) {
            return ((int[]) this.f1071l)[7];
        }
        return 65535;
    }

    @Override // h3.j
    public boolean i(h3.k kVar, h3.k kVar2, int i6, int i7, int i8) {
        boolean z5;
        C1793h c1793h = kVar.f21668c;
        if (c1793h.f21659b == 1) {
            int i9 = i6 / i7;
            int i10 = i6 % i7;
            if (kVar2.f21668c != null) {
                String str = c1793h.f21661d;
                CharsetEncoder charsetEncoder = (CharsetEncoder) this.f1071l;
                if (charsetEncoder.canEncode(str) != charsetEncoder.canEncode(kVar2.f21668c.f21661d)) {
                    z5 = true;
                    if (i10 <= 0 && i10 < this.f1070k && i9 < 3 && i8 < 2 && !z5) {
                        return true;
                    }
                }
            }
            z5 = false;
            if (i10 <= 0) {
            }
        }
        return false;
    }

    public void j(int i6, int i7) {
        if (i6 >= 0) {
            int[] iArr = (int[]) this.f1071l;
            if (i6 < iArr.length) {
                this.f1070k = (1 << i6) | this.f1070k;
                iArr[i6] = i7;
            }
        }
    }

    @Override // E1.i
    public void k(JsonWriter jsonWriter) {
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("code").value(this.f1070k);
        jsonWriter.endObject();
        j.e(jsonWriter, (Map) this.f1071l);
        jsonWriter.endObject();
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo6l(Object obj) {
        int i6 = this.f1070k;
        ((Lq) this.f1071l).b(i6, (String) obj);
    }

    public int m(int i6) {
        v vVar;
        float f6 = -1;
        SparseArray sparseArray = (SparseArray) this.f1071l;
        int i7 = 0;
        if (-1 == i6) {
            if (i6 == -1) {
                vVar = (v) sparseArray.valueAt(0);
            } else {
                vVar = (v) sparseArray.get(-1);
            }
            if (vVar != null) {
                while (true) {
                    ArrayList arrayList = vVar.f5844b;
                    if (i7 < arrayList.size()) {
                        if (((w) arrayList.get(i7)).a(f6, f6)) {
                            break;
                        }
                        i7++;
                    } else {
                        i7 = -1;
                        break;
                    }
                }
                if (-1 != i7) {
                    if (i7 == -1) {
                        return vVar.f5845c;
                    }
                    return ((w) vVar.f5844b.get(i7)).e;
                }
            }
        } else {
            v vVar2 = (v) sparseArray.get(i6);
            if (vVar2 != null) {
                while (true) {
                    ArrayList arrayList2 = vVar2.f5844b;
                    if (i7 < arrayList2.size()) {
                        if (((w) arrayList2.get(i7)).a(f6, f6)) {
                            break;
                        }
                        i7++;
                    } else {
                        i7 = -1;
                        break;
                    }
                }
                if (i7 == -1) {
                    return vVar2.f5845c;
                }
                return ((w) vVar2.f5844b.get(i7)).e;
            }
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public String n(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        ?? r32 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            sb.append(((String) arrayList.get(i6)).toLowerCase(Locale.US));
            sb.append('\n');
        }
        String[] split = sb.toString().split("\n");
        if (split.length == 0) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 10);
        PriorityQueue priorityQueue = new PriorityQueue(this.f1070k, new B2(3));
        int i7 = 0;
        while (i7 < split.length) {
            String[] x2 = K.x(split[i7], r32);
            if (x2.length != 0) {
                int length = x2.length;
                int i8 = this.f1070k;
                if (length < 6) {
                    L.T(i8, L.X(length, x2), L.F(x2, r32, length), length, priorityQueue);
                } else {
                    long X5 = L.X(6, x2);
                    L.T(i8, X5, L.F(x2, r32, 6), 6, priorityQueue);
                    int i9 = 1;
                    while (true) {
                        int length2 = x2.length;
                        if (i9 < length2 - 5) {
                            int d6 = K.d(x2[i9 - 1]);
                            int d7 = K.d(x2[i9 + 5]);
                            int i10 = i9;
                            ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                            String F4 = L.F(x2, i10, 6);
                            X5 = (((d7 + 2147483647L) % 1073807359) + (((((X5 + 1073807359) - ((((d6 + 2147483647L) % 1073807359) * L.d(5, 16785407L)) % 1073807359)) % 1073807359) * 16785407) % 1073807359)) % 1073807359;
                            L.T(i8, X5, F4, length2, priorityQueue);
                            i9 = i10 + 1;
                            split = split;
                            byteArrayOutputStream = byteArrayOutputStream2;
                        }
                    }
                }
            }
            i7++;
            split = split;
            byteArrayOutputStream = byteArrayOutputStream;
            r32 = 0;
        }
        ByteArrayOutputStream byteArrayOutputStream3 = byteArrayOutputStream;
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                base64OutputStream.write(((Q5) this.f1071l).i1(((R5) it.next()).f9951b));
            } catch (IOException unused) {
                k.f();
            }
        }
        try {
            base64OutputStream.close();
        } catch (IOException unused2) {
            k.f();
        }
        try {
            byteArrayOutputStream3.close();
            return byteArrayOutputStream3.toString();
        } catch (IOException unused3) {
            k.f();
            return "";
        }
    }

    public long o(int i6) {
        if (i6 >= 0 && i6 < this.f1070k) {
            return ((long[]) this.f1071l)[i6];
        }
        throw new IndexOutOfBoundsException(Up.i(i6, this.f1070k, "Invalid index ", ", size is "));
    }

    @Override // r2.InterfaceC2092a
    public Object p(r2.l lVar) {
        if (lVar.f()) {
            Qs qs = (Qs) lVar.d();
            byte[] d6 = ((C0633f4) ((C0459b4) this.f1071l).b()).d();
            qs.getClass();
            C1199s1 c1199s1 = new C1199s1(qs, d6);
            c1199s1.f14059b = this.f1070k;
            c1199s1.d();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public long q(B b2) {
        int i6;
        C0660fo c0660fo = (C0660fo) this.f1071l;
        int i7 = 0;
        b2.D(c0660fo.f12171a, 0, 1, false);
        int i8 = c0660fo.f12171a[0] & 255;
        if (i8 != 0) {
            int i9 = 128;
            int i10 = 0;
            while (true) {
                i6 = i10 + 1;
                if ((i8 & i9) != 0) {
                    break;
                }
                i9 >>= 1;
                i10 = i6;
            }
            int i11 = i8 & (~i9);
            b2.D(c0660fo.f12171a, 1, i10, false);
            while (i7 < i10) {
                i7++;
                i11 = (c0660fo.f12171a[i7] & 255) + (i11 << 8);
            }
            this.f1070k += i6;
            return i11;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.ZE
    public MediaCodecInfo v(int i6) {
        if (((MediaCodecInfo[]) this.f1071l) == null) {
            this.f1071l = new MediaCodecList(this.f1070k).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f1071l)[i6];
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        r.f67A.g.i("BufferingUrlPinger.attributionReportingManager", th);
    }

    public /* synthetic */ h(int i6, Map map) {
        this.f1070k = i6;
        this.f1071l = map;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0057. Please report as an issue. */
    public h(Context context, XmlResourceParser xmlResourceParser) {
        this.f1070k = -1;
        this.f1071l = new SparseArray();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), t.f5836s);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 0) {
                this.f1070k = obtainStyledAttributes.getResourceId(index, this.f1070k);
            }
        }
        obtainStyledAttributes.recycle();
        try {
            int eventType = xmlResourceParser.getEventType();
            v vVar = null;
            while (true) {
                char c6 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    if (c6 == 2) {
                        vVar = new v(context, xmlResourceParser);
                        ((SparseArray) this.f1071l).put(vVar.f5843a, vVar);
                    } else if (c6 == 3) {
                        w wVar = new w(context, xmlResourceParser);
                        if (vVar != null) {
                            vVar.f5844b.add(wVar);
                        }
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public h(Context context) {
        int c6 = androidx.appcompat.app.h.c(context, 0);
        this.f1071l = new androidx.appcompat.app.d(new ContextThemeWrapper(context, androidx.appcompat.app.h.c(context, c6)));
        this.f1070k = c6;
    }

    public h(int i6, boolean z5) {
        switch (i6) {
            case 3:
                this.f1071l = new int[10];
                return;
            case 6:
                this.f1071l = new C0660fo(8);
                return;
            case 8:
                this.f1071l = new long[32];
                return;
            case 15:
                this.f1071l = Bitmap.CompressFormat.JPEG;
                this.f1070k = 100;
                return;
            default:
                this.f1070k = 1;
                this.f1071l = Collections.singletonList(null);
                return;
        }
    }
}
