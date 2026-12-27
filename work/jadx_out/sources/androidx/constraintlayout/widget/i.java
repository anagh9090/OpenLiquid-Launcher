package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f5697a;

    /* renamed from: b, reason: collision with root package name */
    public int f5698b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f5699c = -1;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f5700d = new SparseArray();
    public final SparseArray e = new SparseArray();

    public i(Context context, ConstraintLayout constraintLayout, int i6) {
        this.f5697a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            int eventType = xml.getEventType();
            g gVar = null;
            while (true) {
                char c6 = 1;
                if (eventType != 1) {
                    if (eventType == 2) {
                        String name = xml.getName();
                        switch (name.hashCode()) {
                            case -1349929691:
                                if (name.equals("ConstraintSet")) {
                                    c6 = 4;
                                    break;
                                }
                                break;
                            case 80204913:
                                if (name.equals("State")) {
                                    c6 = 2;
                                    break;
                                }
                                break;
                            case 1382829617:
                                if (name.equals("StateSet")) {
                                    break;
                                }
                                break;
                            case 1657696882:
                                if (name.equals("layoutDescription")) {
                                    c6 = 0;
                                    break;
                                }
                                break;
                            case 1901439077:
                                if (name.equals("Variant")) {
                                    c6 = 3;
                                    break;
                                }
                                break;
                        }
                        c6 = 65535;
                        if (c6 != 2) {
                            if (c6 != 3) {
                                if (c6 == 4) {
                                    a(context, xml);
                                }
                            } else {
                                h hVar = new h(context, xml);
                                if (gVar != null) {
                                    gVar.f5689b.add(hVar);
                                }
                            }
                        } else {
                            g gVar2 = new g(context, xml);
                            this.f5700d.put(gVar2.f5688a, gVar2);
                            gVar = gVar2;
                        }
                    }
                    eventType = xml.next();
                } else {
                    return;
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        int i6;
        p pVar = new p();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i7 = 0; i7 < attributeCount; i7++) {
            String attributeName = xmlResourceParser.getAttributeName(i7);
            String attributeValue = xmlResourceParser.getAttributeValue(i7);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                if (attributeValue.contains("/")) {
                    i6 = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName());
                } else {
                    i6 = -1;
                }
                if (i6 == -1 && attributeValue.length() > 1) {
                    i6 = Integer.parseInt(attributeValue.substring(1));
                }
                pVar.m(context, xmlResourceParser);
                this.e.put(i6, pVar);
                return;
            }
        }
    }

    public final void b(int i6, float f6, float f7) {
        p pVar;
        g gVar;
        p pVar2;
        int i7 = this.f5698b;
        SparseArray sparseArray = this.f5700d;
        int i8 = 0;
        ConstraintLayout constraintLayout = this.f5697a;
        if (i7 == i6) {
            if (i6 == -1) {
                gVar = (g) sparseArray.valueAt(0);
            } else {
                gVar = (g) sparseArray.get(i7);
            }
            int i9 = this.f5699c;
            if (i9 == -1 || !((h) gVar.f5689b.get(i9)).a(f6, f7)) {
                while (true) {
                    ArrayList arrayList = gVar.f5689b;
                    if (i8 < arrayList.size()) {
                        if (((h) arrayList.get(i8)).a(f6, f7)) {
                            break;
                        } else {
                            i8++;
                        }
                    } else {
                        i8 = -1;
                        break;
                    }
                }
                if (this.f5699c != i8) {
                    ArrayList arrayList2 = gVar.f5689b;
                    if (i8 == -1) {
                        pVar2 = null;
                    } else {
                        pVar2 = ((h) arrayList2.get(i8)).f5696f;
                    }
                    if (i8 != -1) {
                        int i10 = ((h) arrayList2.get(i8)).e;
                    }
                    if (pVar2 != null) {
                        this.f5699c = i8;
                        pVar2.b(constraintLayout);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.f5698b = i6;
        g gVar2 = (g) sparseArray.get(i6);
        while (true) {
            ArrayList arrayList3 = gVar2.f5689b;
            if (i8 < arrayList3.size()) {
                if (((h) arrayList3.get(i8)).a(f6, f7)) {
                    break;
                } else {
                    i8++;
                }
            } else {
                i8 = -1;
                break;
            }
        }
        ArrayList arrayList4 = gVar2.f5689b;
        if (i8 == -1) {
            pVar = gVar2.f5691d;
        } else {
            pVar = ((h) arrayList4.get(i8)).f5696f;
        }
        if (i8 != -1) {
            int i11 = ((h) arrayList4.get(i8)).e;
        }
        if (pVar == null) {
            return;
        }
        this.f5699c = i8;
        pVar.b(constraintLayout);
    }
}
