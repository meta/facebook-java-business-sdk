/*
 * Copyright (c) Meta Platforms, Inc. and affiliates.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.facebook.ads.sdk.customtype;

import com.google.gson.GsonBuilder;
import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/** Preserves JSON number representations in otherwise untyped model fields. */
public final class PreciseObjectAdapter extends TypeAdapter<Object> {
  private static final TypeAdapter<Object> DELEGATE = new GsonBuilder()
      .setObjectToNumberStrategy(ToNumberPolicy.LAZILY_PARSED_NUMBER)
      .create().getAdapter(Object.class);

  @Override
  public Object read(JsonReader reader) throws IOException {
    return DELEGATE.read(reader);
  }

  @Override
  public void write(JsonWriter writer, Object value) throws IOException {
    DELEGATE.write(writer, value);
  }
}
