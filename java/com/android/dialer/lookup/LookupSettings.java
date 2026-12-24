/*
 * Copyright (C) 2014 Xiao-Long Chen <chillermillerlong@hotmail.com>
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.dialer.lookup;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;

import java.util.List;

public final class LookupSettings {
  private static final String TAG = LookupSettings.class.getSimpleName();

  /** Forward lookup providers */
  public static final String FLP_GOOGLE = "Google";
  public static final String FLP_OPENSTREETMAP = "OpenStreetMap";
  public static final String FLP_DEFAULT = FLP_GOOGLE;

  /** People lookup providers */
  public static final String PLP_AUSKUNFT = "Auskunft";
  public static final String PLP_DEFAULT = PLP_AUSKUNFT;

  /** Reverse lookup providers */
  public static final String RLP_OPENCNAM = "OpenCnam";
  public static final String RLP_YELLOWPAGES = "YellowPages";
  public static final String RLP_YELLOWPAGES_CA = "YellowPages_CA";
  public static final String RLP_ZABASEARCH = "ZabaSearch";
  public static final String RLP_CYNGN_CHINESE = "CyngnChinese";
  public static final String RLP_DASTELEFONBUCH = "DasTelefonbuch";
  public static final String RLP_AUSKUNFT = "Auskunft";
  public static final String RLP_DEFAULT = RLP_OPENCNAM;

  /** Settings keys */
  public static final String ENABLE_FORWARD_LOOKUP = "enable_forward_lookup";
  public static final String ENABLE_PEOPLE_LOOKUP = "enable_people_lookup";
  public static final String ENABLE_REVERSE_LOOKUP = "enable_reverse_lookup";
  public static final String FORWARD_LOOKUP_PROVIDER = "forward_lookup_provider";
  public static final String PEOPLE_LOOKUP_PROVIDER = "people_lookup_provider";
  public static final String REVERSE_LOOKUP_PROVIDER = "reverse_lookup_provider";
  public static final String DIALER_OPENCNAM_ACCOUNT_SID = "dialer_opencnam_account_sid";
  public static final String DIALER_OPENCNAM_AUTH_TOKEN = "dialer_opencnam_auth_token";

  private LookupSettings() {
  }

  public static boolean isForwardLookupEnabled(Context context) {
    return Settings.System.getInt(context.getContentResolver(),
        ENABLE_FORWARD_LOOKUP, 0) != 0;
  }

  public static boolean isPeopleLookupEnabled(Context context) {
    return Settings.System.getInt(context.getContentResolver(),
        ENABLE_PEOPLE_LOOKUP, 0) != 0;
  }

  public static boolean isReverseLookupEnabled(Context context) {
    return Settings.System.getInt(context.getContentResolver(),
        ENABLE_REVERSE_LOOKUP, 0) != 0;
  }

  public static String getForwardLookupProvider(Context context) {
    return getLookupProvider(context, FORWARD_LOOKUP_PROVIDER, FLP_DEFAULT);
  }

  public static String getPeopleLookupProvider(Context context) {
    return getLookupProvider(context, PEOPLE_LOOKUP_PROVIDER, PLP_DEFAULT);
  }

  public static String getReverseLookupProvider(Context context) {
    String provider = getLookupProvider(context, REVERSE_LOOKUP_PROVIDER, RLP_DEFAULT);

    if ("Google".equals(provider)) {
      Settings.System.putString(context.getContentResolver(),
          REVERSE_LOOKUP_PROVIDER, RLP_DEFAULT);
      provider = RLP_DEFAULT;
    }

    return provider;
  }

  private static String getLookupProvider(Context context, String key, String defaultValue) {
    ContentResolver cr = context.getContentResolver();
    String provider = Settings.System.getString(cr, key);

    if (provider == null) {
      Settings.System.putString(cr, key, defaultValue);
      return defaultValue;
    }

    return provider;
  }
}
