package M3;

import android.content.ActivityNotFoundException;
import android.content.ContentUris;
import android.content.Intent;
import android.net.Uri;
import android.provider.ContactsContract;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import r0.e0;

/* loaded from: classes.dex */
public final class g extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final ImageView f2139E;

    /* renamed from: F, reason: collision with root package name */
    public final TextView f2140F;

    /* renamed from: G, reason: collision with root package name */
    public final TextView f2141G;

    /* renamed from: H, reason: collision with root package name */
    public final ImageButton f2142H;

    /* renamed from: I, reason: collision with root package name */
    public final ImageButton f2143I;

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ h f2144J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, View view) {
        super(view);
        this.f2144J = hVar;
        ImageView imageView = (ImageView) view.findViewById(R.id.contact_icon);
        this.f2139E = imageView;
        this.f2140F = (TextView) view.findViewById(R.id.contact_initial);
        this.f2141G = (TextView) view.findViewById(R.id.contact_name);
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.contact_message);
        this.f2142H = imageButton;
        ImageButton imageButton2 = (ImageButton) view.findViewById(R.id.contact_call);
        this.f2143I = imageButton2;
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new ViewOutlineProvider());
        final int i6 = 0;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: M3.e

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ g f2138l;

            {
                this.f2138l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int h6;
                int h7;
                String str;
                int h8;
                String str2;
                g gVar = this.f2138l;
                switch (i6) {
                    case 0:
                        h hVar2 = gVar.f2144J;
                        if (hVar2.f2149r != null && (h6 = gVar.h()) != -1) {
                            L3.a aVar = hVar2.f2149r;
                            N3.a aVar2 = (N3.a) hVar2.f2146o.get(h6);
                            aVar.getClass();
                            int i7 = SearchViewLayout.f20334U;
                            SearchViewLayout searchViewLayout = aVar.f2058k;
                            searchViewLayout.getClass();
                            if (aVar2 != null) {
                                long j6 = aVar2.f2184a;
                                if (j6 > 0) {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, j6));
                                    try {
                                        searchViewLayout.getContext().startActivity(intent);
                                        return;
                                    } catch (ActivityNotFoundException unused) {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        h hVar3 = gVar.f2144J;
                        if (hVar3.f2150s != null && (h7 = gVar.h()) != -1) {
                            L3.a aVar3 = hVar3.f2150s;
                            N3.a aVar4 = (N3.a) hVar3.f2146o.get(h7);
                            aVar3.getClass();
                            int i8 = SearchViewLayout.f20334U;
                            SearchViewLayout searchViewLayout2 = aVar3.f2058k;
                            searchViewLayout2.getClass();
                            if (aVar4 != null && (str = aVar4.f2186c) != null && !str.isEmpty()) {
                                Intent intent2 = new Intent("android.intent.action.SENDTO");
                                intent2.setData(Uri.parse("smsto:" + Uri.encode(str)));
                                try {
                                    searchViewLayout2.getContext().startActivity(intent2);
                                    return;
                                } catch (ActivityNotFoundException e) {
                                    e.getMessage();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    default:
                        h hVar4 = gVar.f2144J;
                        if (hVar4.f2151t != null && (h8 = gVar.h()) != -1) {
                            L3.a aVar5 = hVar4.f2151t;
                            N3.a aVar6 = (N3.a) hVar4.f2146o.get(h8);
                            aVar5.getClass();
                            int i9 = SearchViewLayout.f20334U;
                            SearchViewLayout searchViewLayout3 = aVar5.f2058k;
                            searchViewLayout3.getClass();
                            if (aVar6 != null && (str2 = aVar6.f2186c) != null && !str2.isEmpty()) {
                                Intent intent3 = new Intent("android.intent.action.DIAL");
                                intent3.setData(Uri.parse("tel:" + Uri.encode(str2)));
                                try {
                                    searchViewLayout3.getContext().startActivity(intent3);
                                    return;
                                } catch (ActivityNotFoundException | SecurityException e4) {
                                    e4.getMessage();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                }
            }
        });
        final int i7 = 1;
        imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: M3.e

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ g f2138l;

            {
                this.f2138l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int h6;
                int h7;
                String str;
                int h8;
                String str2;
                g gVar = this.f2138l;
                switch (i7) {
                    case 0:
                        h hVar2 = gVar.f2144J;
                        if (hVar2.f2149r != null && (h6 = gVar.h()) != -1) {
                            L3.a aVar = hVar2.f2149r;
                            N3.a aVar2 = (N3.a) hVar2.f2146o.get(h6);
                            aVar.getClass();
                            int i72 = SearchViewLayout.f20334U;
                            SearchViewLayout searchViewLayout = aVar.f2058k;
                            searchViewLayout.getClass();
                            if (aVar2 != null) {
                                long j6 = aVar2.f2184a;
                                if (j6 > 0) {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, j6));
                                    try {
                                        searchViewLayout.getContext().startActivity(intent);
                                        return;
                                    } catch (ActivityNotFoundException unused) {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        h hVar3 = gVar.f2144J;
                        if (hVar3.f2150s != null && (h7 = gVar.h()) != -1) {
                            L3.a aVar3 = hVar3.f2150s;
                            N3.a aVar4 = (N3.a) hVar3.f2146o.get(h7);
                            aVar3.getClass();
                            int i8 = SearchViewLayout.f20334U;
                            SearchViewLayout searchViewLayout2 = aVar3.f2058k;
                            searchViewLayout2.getClass();
                            if (aVar4 != null && (str = aVar4.f2186c) != null && !str.isEmpty()) {
                                Intent intent2 = new Intent("android.intent.action.SENDTO");
                                intent2.setData(Uri.parse("smsto:" + Uri.encode(str)));
                                try {
                                    searchViewLayout2.getContext().startActivity(intent2);
                                    return;
                                } catch (ActivityNotFoundException e) {
                                    e.getMessage();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    default:
                        h hVar4 = gVar.f2144J;
                        if (hVar4.f2151t != null && (h8 = gVar.h()) != -1) {
                            L3.a aVar5 = hVar4.f2151t;
                            N3.a aVar6 = (N3.a) hVar4.f2146o.get(h8);
                            aVar5.getClass();
                            int i9 = SearchViewLayout.f20334U;
                            SearchViewLayout searchViewLayout3 = aVar5.f2058k;
                            searchViewLayout3.getClass();
                            if (aVar6 != null && (str2 = aVar6.f2186c) != null && !str2.isEmpty()) {
                                Intent intent3 = new Intent("android.intent.action.DIAL");
                                intent3.setData(Uri.parse("tel:" + Uri.encode(str2)));
                                try {
                                    searchViewLayout3.getContext().startActivity(intent3);
                                    return;
                                } catch (ActivityNotFoundException | SecurityException e4) {
                                    e4.getMessage();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                }
            }
        });
        final int i8 = 2;
        imageButton2.setOnClickListener(new View.OnClickListener(this) { // from class: M3.e

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ g f2138l;

            {
                this.f2138l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int h6;
                int h7;
                String str;
                int h8;
                String str2;
                g gVar = this.f2138l;
                switch (i8) {
                    case 0:
                        h hVar2 = gVar.f2144J;
                        if (hVar2.f2149r != null && (h6 = gVar.h()) != -1) {
                            L3.a aVar = hVar2.f2149r;
                            N3.a aVar2 = (N3.a) hVar2.f2146o.get(h6);
                            aVar.getClass();
                            int i72 = SearchViewLayout.f20334U;
                            SearchViewLayout searchViewLayout = aVar.f2058k;
                            searchViewLayout.getClass();
                            if (aVar2 != null) {
                                long j6 = aVar2.f2184a;
                                if (j6 > 0) {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, j6));
                                    try {
                                        searchViewLayout.getContext().startActivity(intent);
                                        return;
                                    } catch (ActivityNotFoundException unused) {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        h hVar3 = gVar.f2144J;
                        if (hVar3.f2150s != null && (h7 = gVar.h()) != -1) {
                            L3.a aVar3 = hVar3.f2150s;
                            N3.a aVar4 = (N3.a) hVar3.f2146o.get(h7);
                            aVar3.getClass();
                            int i82 = SearchViewLayout.f20334U;
                            SearchViewLayout searchViewLayout2 = aVar3.f2058k;
                            searchViewLayout2.getClass();
                            if (aVar4 != null && (str = aVar4.f2186c) != null && !str.isEmpty()) {
                                Intent intent2 = new Intent("android.intent.action.SENDTO");
                                intent2.setData(Uri.parse("smsto:" + Uri.encode(str)));
                                try {
                                    searchViewLayout2.getContext().startActivity(intent2);
                                    return;
                                } catch (ActivityNotFoundException e) {
                                    e.getMessage();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    default:
                        h hVar4 = gVar.f2144J;
                        if (hVar4.f2151t != null && (h8 = gVar.h()) != -1) {
                            L3.a aVar5 = hVar4.f2151t;
                            N3.a aVar6 = (N3.a) hVar4.f2146o.get(h8);
                            aVar5.getClass();
                            int i9 = SearchViewLayout.f20334U;
                            SearchViewLayout searchViewLayout3 = aVar5.f2058k;
                            searchViewLayout3.getClass();
                            if (aVar6 != null && (str2 = aVar6.f2186c) != null && !str2.isEmpty()) {
                                Intent intent3 = new Intent("android.intent.action.DIAL");
                                intent3.setData(Uri.parse("tel:" + Uri.encode(str2)));
                                try {
                                    searchViewLayout3.getContext().startActivity(intent3);
                                    return;
                                } catch (ActivityNotFoundException | SecurityException e4) {
                                    e4.getMessage();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                }
            }
        });
    }
}
