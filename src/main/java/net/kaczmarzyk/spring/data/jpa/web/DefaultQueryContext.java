/*
 * Copyright 2014-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.kaczmarzyk.spring.data.jpa.web;

import net.kaczmarzyk.spring.data.jpa.utils.Alias;
import net.kaczmarzyk.spring.data.jpa.utils.QueryContext;
import org.apache.commons.lang3.tuple.Pair;
import jakarta.persistence.criteria.Fetch;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

/**
 * @author Tomasz Kaczmarzyk
 */
public class DefaultQueryContext implements QueryContext {

    private Map<Alias, Function<Root<?>, Join<?, ?>>> contextMap;

    private Map<String, Fetch<?, ?>> evaluatedJoinFetch;

    private Map<Alias, Join<?, ?>> rootCache;

    public DefaultQueryContext() {
        this.contextMap = new HashMap<>();
        this.evaluatedJoinFetch = new HashMap<>();
        this.rootCache = new HashMap<>();
    }

    @Override
    public boolean existsJoin(String key, Root<?> root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Join<?, ?> getEvaluated(String key, Root<?> root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putLazyVal(Alias key, Function<Root<?>, Join<?, ?>> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Fetch<?, ?> getEvaluatedJoinFetch(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putEvaluatedJoinFetch(String key, Fetch<?, ?> fetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
