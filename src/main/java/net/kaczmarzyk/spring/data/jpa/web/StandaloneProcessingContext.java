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

import net.kaczmarzyk.spring.data.jpa.utils.QueryContext;
import net.kaczmarzyk.spring.data.jpa.web.annotation.MissingPathVarPolicy;
import java.lang.annotation.Annotation;
import java.util.Map;
import static java.util.Objects.isNull;
import static net.kaczmarzyk.spring.data.jpa.web.annotation.MissingPathVarPolicy.EXCEPTION;

/**
 * The purpose of this class is to handle non-web specification building.
 *
 * @author Jakub Radlica
 * @author Kacper Leśniak (Tratif sp. z o.o.)
 *
 * @see net.kaczmarzyk.spring.data.jpa.utils.SpecificationBuilder
 */
public class StandaloneProcessingContext implements ProcessingContext {

    private Class<?> specInterface;

    private Map<String, String[]> fallbackArgumentValues;

    private Map<String, String> pathVariableArgs;

    private Map<String, String[]> parameterArgs;

    private Map<String, String> headerArgs;

    private Map<String, String[]> bodyParams;

    private QueryContext queryContext;

    public StandaloneProcessingContext(Class<?> specInterface, Map<String, String[]> fallbackArgumentValues, Map<String, String> pathVariableArgs, Map<String, String[]> parameterArgs, Map<String, String> headerArgs, Map<String, String[]> bodyParams) {
        this.specInterface = specInterface;
        this.fallbackArgumentValues = fallbackArgumentValues;
        this.pathVariableArgs = pathVariableArgs;
        this.parameterArgs = parameterArgs;
        this.headerArgs = headerArgs;
        this.bodyParams = bodyParams;
        this.queryContext = new DefaultQueryContext();
    }

    @Override
    public Class<?> getParameterType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Annotation[] getParameterAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryContext queryContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRequestHeaderValue(String headerKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getParameterValues(String webParamName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPathVariableValue(String pathVariableName, MissingPathVarPolicy missingPathVarPolicy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getBodyParamValues(String bodyParamName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String[] getFallbackValues(String argName) {
        return fallbackArgumentValues.get(argName);
    }

    private String getFallbackValue(String argName) {
        if (!fallbackArgumentValues.containsKey(argName) || fallbackArgumentValues.get(argName).length == 0) {
            return null;
        }
        return fallbackArgumentValues.get(argName)[0];
    }
}
