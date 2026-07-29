<#ftl encoding='UTF-8'>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:fcub="http://fcubs.ofss.com/service/FCUBSCustomerService">
    <soapenv:Header/>
    <soapenv:Body>
        <fcub:CREATECUSTOMER_FSFS_REQ>
            <fcub:FCUBS_HEADER>
                <fcub:SOURCE>EXTSYS</fcub:SOURCE>
                <fcub:UBSCOMP>FCUBS</fcub:UBSCOMP>
                <#if correlationId??>
                    <fcub:CORRELID>${correlationId}</fcub:CORRELID>
                </#if>
                <fcub:USERID>${channelCode}</fcub:USERID>
                <fcub:BRANCH>${branchCode}</fcub:BRANCH>
                <fcub:SERVICE>FCUBSCustomerService</fcub:SERVICE>
                <fcub:OPERATION>CreateCustomer</fcub:OPERATION>
            </fcub:FCUBS_HEADER>
            <fcub:FCUBS_BODY>
                <fcub:Customer-Full>
                    <fcub:CTYPE>I</fcub:CTYPE>
                    <fcub:CCATEG>${customerCategory}</fcub:CCATEG>
                    <fcub:NAME>${firstName} ${lastName}</fcub:NAME>
                    <#if registerAddress??>
                        <#if registerAddress.villageName??>
                            <fcub:ADDRLN1>${registerAddress.villageName}</fcub:ADDRLN1>
                        </#if>
                        <#if registerAddress.communeName??>
                            <fcub:ADDRLN2>${registerAddress.communeName}</fcub:ADDRLN2>
                        </#if>
                        <#if registerAddress.districtName??>
                            <fcub:ADDRLN3>${registerAddress.districtName}</fcub:ADDRLN3>
                        </#if>
                        <#if registerAddress.provinceName??>
                            <fcub:ADDRLN4>${registerAddress.provinceName}</fcub:ADDRLN4>
                        </#if>
                        <#if registerAddress.pinCode??>
                            <fcub:PIN_CODE>${registerAddress.pinCode}</fcub:PIN_CODE>
                        </#if>
                        <#if registerAddress.countryId??>
                            <fcub:COUNTRY>${registerAddress.countryId}</fcub:COUNTRY>
                        </#if>
                    </#if>
                    <fcub:NLTY>${nationality}</fcub:NLTY>
                    <#if issuedDate??>
                        <fcub:CIFCREATIONDT>${issuedDate}</fcub:CIFCREATIONDT>
                    </#if>
                    <fcub:TRACK_LIMITS>Y</fcub:TRACK_LIMITS>
                    <fcub:SNAME>${shortName}</fcub:SNAME>
                    <fcub:FULLNAME>${firstName} ${lastName}</fcub:FULLNAME>
                    <fcub:UIDNAME>${idType}</fcub:UIDNAME>
                    <fcub:UIDVAL>${idNumber}</fcub:UIDVAL>
                    <fcub:LOC>KH</fcub:LOC>
                    <fcub:MEDIA>MAIL</fcub:MEDIA>
                    <fcub:PRIVATE_CUSTOMER>N</fcub:PRIVATE_CUSTOMER>
                    <#if firstNameKh??>
                        <fcub:UDF4>${firstNameKh}</fcub:UDF4>
                    </#if>
                    <#if lastNameKh??>
                        <fcub:UDF5>${lastNameKh}</fcub:UDF5>
                    </#if>
                    <fcub:Custpersonal>
                        <fcub:TITLE>${title}</fcub:TITLE>
                        <fcub:FSTNAME>${firstName}</fcub:FSTNAME>
                        <fcub:LSTNAME>${lastName}</fcub:LSTNAME>
                        <fcub:DOB>${dob}</fcub:DOB>
                        <fcub:GENDR>${gender}</fcub:GENDR>
                        <fcub:NLTY>${nationality}</fcub:NLTY>
                        <fcub:RESSTATUS>${resident}</fcub:RESSTATUS>
                        <#if birthAddress??>
                            <#if birthAddress.villageName??>
                                <fcub:DADD1>${birthAddress.villageName}</fcub:DADD1>
                            </#if>
                            <#if birthAddress.communeName??>
                                <fcub:DADD2>${birthAddress.communeName}</fcub:DADD2>
                            </#if>
                            <#if birthAddress.districtName??>
                                <fcub:DADD3>${birthAddress.districtName}</fcub:DADD3>
                            </#if>
                            <#if birthAddress.provinceName??>
                                <fcub:DADD4>${birthAddress.provinceName}</fcub:DADD4>
                            </#if>
                            <#if birthAddress.pinCode??>
                                <fcub:DPIN_CODE>${birthAddress.pinCode}</fcub:DPIN_CODE>
                            </#if>
                            <#if birthAddress.placeOfBirth??>
                                <fcub:PLACEOFBIRTH>${birthAddress.placeOfBirth}</fcub:PLACEOFBIRTH>
                            </#if>
                        </#if>
                        <#if strMsisdn??>
                            <fcub:MOBNUM>${strMsisdn}</fcub:MOBNUM>
                        </#if>
                        <#if telephone?has_content>
                            <fcub:TELEPHNO>${telephone}</fcub:TELEPHNO>
                        </#if>
                        <#if mobIsdCode?has_content>
                            <fcub:MOBISDNO>${mobIsdCode}</fcub:MOBISDNO>
                        </#if>
                        <fcub:LANG>ENG</fcub:LANG>
                        <#if guardian??>
                            <fcub:GUARDIAN>${guardian}</fcub:GUARDIAN>
                        </#if>
                        <#if minor??>
                            <fcub:MINOR>${minor}</fcub:MINOR>
                        </#if>
                    </fcub:Custpersonal>
                    <fcub:Cust-Liab>
                        <fcub:OVERLIMIT>99999999999</fcub:OVERLIMIT>
                    </fcub:Cust-Liab>
                    <!-- UDF fields -->
                    <#if maritalStatus??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>MARITAL_STATUS</fcub:FLDNAM>
                            <fcub:FLDVAL>${maritalStatus}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if idExpiryDate??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>ID_EXPIRY_DATE</fcub:FLDNAM>
                            <fcub:FLDVAL>${idExpiryDate}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if sourceOfFund??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>SOURCE_OF_INCOME</fcub:FLDNAM>
                            <fcub:FLDVAL>${sourceOfFund}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if monthlyAvgIncome??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>MONTHLY_INCOME</fcub:FLDNAM>
                            <fcub:FLDVAL>${monthlyAvgIncome}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if sector??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>INDUSTRY_SECTOR</fcub:FLDNAM>
                            <fcub:FLDVAL>${sector}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if occupationId??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>OCCUPATION</fcub:FLDNAM>
                            <fcub:FLDVAL>${occupationId}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if companyName??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>COMPANY_NAME</fcub:FLDNAM>
                            <fcub:FLDVAL>${companyName}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if companyAddress??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>COMPANY_ADDRESS</fcub:FLDNAM>
                            <fcub:FLDVAL>${companyAddress}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if jobLongevity??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>JOB_LENGTH</fcub:FLDNAM>
                            <fcub:FLDVAL>${jobLongevity}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if usTin??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>US_TIN</fcub:FLDNAM>
                            <fcub:FLDVAL>${usTin}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if amlCheck??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>AML_CHECK</fcub:FLDNAM>
                            <fcub:FLDVAL>${amlCheck}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if amlVerification??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>AML_VERIFICATION</fcub:FLDNAM>
                            <fcub:FLDVAL>${amlVerification}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if amlRiskLevel??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>AML_RISK_LEVEL</fcub:FLDNAM>
                            <fcub:FLDVAL>${amlRiskLevel}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if amlRemark??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>AML_REMARK</fcub:FLDNAM>
                            <fcub:FLDVAL>${amlRemark}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if employmentBookId??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>EMPLOYMENT_ID</fcub:FLDNAM>
                            <fcub:FLDVAL>${employmentBookId}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if selfie??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>SELFIE</fcub:FLDNAM>
                            <fcub:FLDVAL>${selfie}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if hyperlinkPic??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>HYPERLINK_PIC</fcub:FLDNAM>
                            <fcub:FLDVAL>${hyperlinkPic}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if hyperlinkShop??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>HYPERLINK_SHOP</fcub:FLDNAM>
                            <fcub:FLDVAL>${hyperlinkShop}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if uniContAcceptDate??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>UNIVERSAL_CONTRACT_ACCEPTANCE_DATE</fcub:FLDNAM>
                            <fcub:FLDVAL>${uniContAcceptDate}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                    <#if uniContAcceptChannel??>
                        <fcub:UDFDETAILS>
                            <fcub:FLDNAM>UNIVERSAL_CONTRACT_ACCEPTANCE_CHNL</fcub:FLDNAM>
                            <fcub:FLDVAL>${uniContAcceptChannel}</fcub:FLDVAL>
                        </fcub:UDFDETAILS>
                    </#if>
                </fcub:Customer-Full>
            </fcub:FCUBS_BODY>
        </fcub:CREATECUSTOMER_FSFS_REQ>
    </soapenv:Body>
</soapenv:Envelope>