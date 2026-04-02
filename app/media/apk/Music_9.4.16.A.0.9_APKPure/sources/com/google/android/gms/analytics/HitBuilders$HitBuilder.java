package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.internal.gtm.zzen;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class HitBuilders$HitBuilder {
    ProductAction zza;
    private final Map zze = new HashMap();
    final Map zzb = new HashMap();
    final List zzc = new ArrayList();
    final List zzd = new ArrayList();

    public HitBuilders$HitBuilder addImpression(Product product, String str) {
        if (product == null) {
            zzen.zze("product should be non-null");
            return this;
        }
        if (str == null) {
            str = GoogleAnalyticsConstants.EMPTY_LABEL;
        }
        if (!this.zzb.containsKey(str)) {
            this.zzb.put(str, new ArrayList());
        }
        ((List) this.zzb.get(str)).add(product);
        return this;
    }

    public HitBuilders$HitBuilder addProduct(Product product) {
        if (product == null) {
            zzen.zze("product should be non-null");
            return this;
        }
        this.zzd.add(product);
        return this;
    }

    public HitBuilders$HitBuilder addPromotion(Promotion promotion) {
        if (promotion == null) {
            zzen.zze("promotion should be non-null");
            return this;
        }
        this.zzc.add(promotion);
        return this;
    }

    public Map build() {
        HashMap hashMap = new HashMap(this.zze);
        ProductAction productAction = this.zza;
        if (productAction != null) {
            hashMap.putAll(productAction.zza());
        }
        int i = 1;
        for (Promotion promotion : this.zzc) {
            hashMap.putAll(promotion.zza(zzd.zzl(i)));
            i++;
        }
        int i2 = 1;
        for (Product product : this.zzd) {
            hashMap.putAll(product.zza(zzd.zzj(i2)));
            i2++;
        }
        int i3 = 1;
        for (Map.Entry entry : this.zzb.entrySet()) {
            String zzg = zzd.zzg(i3);
            int i4 = 1;
            for (Product product2 : (List) entry.getValue()) {
                hashMap.putAll(product2.zza(zzg.concat(zzd.zzi(i4))));
                i4++;
            }
            if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                hashMap.put(zzg.concat("nm"), (String) entry.getKey());
            }
            i3++;
        }
        return hashMap;
    }

    public final HitBuilders$HitBuilder set(String str, String str2) {
        if (str != null) {
            this.zze.put(str, str2);
        } else {
            zzen.zze("HitBuilder.set() called with a null paramName.");
        }
        return this;
    }

    public final HitBuilders$HitBuilder setAll(Map map) {
        if (map == null) {
            return this;
        }
        this.zze.putAll(new HashMap(map));
        return this;
    }

    public HitBuilders$HitBuilder setProductAction(ProductAction productAction) {
        this.zza = productAction;
        return this;
    }
}
